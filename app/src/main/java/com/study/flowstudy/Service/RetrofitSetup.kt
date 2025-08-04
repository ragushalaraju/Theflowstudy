package com.study.flowstudy.Service

import android.content.Context
import okhttp3.Cookie
import okhttp3.CookieJar
import okhttp3.HttpUrl
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object RetrofitSetup {

    private const val baseURL = "https://marvinruchulu.com/"
    private const val PREFS_NAME = "CookiesPrefs"
    private const val COOKIES_KEY = "cookies"

    // CookieJar implementation to handle session cookies with SharedPreferences persistence
    private fun createPersistentCookieJar(context: Context): CookieJar {
        return object : CookieJar {
            private val sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

            override fun saveFromResponse(url: HttpUrl, cookies: List<Cookie>) {
                // Convert cookies list to a string and save to SharedPreferences
                val cookieStrings = cookies.joinToString(";") { cookie -> "${cookie.name}=${cookie.value}" }
                sharedPreferences.edit().putString(COOKIES_KEY, cookieStrings).apply()
            }

            override fun loadForRequest(url: HttpUrl): List<Cookie> {
                // Retrieve the cookie string and convert back to list of cookies
                val cookieString = sharedPreferences.getString(COOKIES_KEY, null) ?: return emptyList()
                return cookieString.split(";").mapNotNull {
                    val parts = it.split("=")
                    if (parts.size == 2) {
                        Cookie.Builder()
                            .name(parts[0])
                            .value(parts[1])
                            .domain(url.host)
                            .build()
                    } else null
                }
            }
        }
    }

    // Create a logging interceptor
    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    // Build the OkHttpClient with the persistent CookieJar and loggingInterceptor
    fun buildHttpClient(context: Context): OkHttpClient {
        return OkHttpClient.Builder()
            .cookieJar(createPersistentCookieJar(context))
            .addInterceptor(loggingInterceptor)
            .connectTimeout(60, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .writeTimeout(60, TimeUnit.SECONDS)
            .build()
    }

    // Create the Retrofit instance with the logging-enabled OkHttpClient
    fun api(context: Context): API_Services {
        return Retrofit.Builder()
            .baseUrl(baseURL)
            .client(buildHttpClient(context)) // Use the OkHttpClient with persistent cookies and logging
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(API_Services::class.java)
    }
}