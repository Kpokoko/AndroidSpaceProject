package com.example.androidspaceproject.data.api

import android.content.Context
import com.chuckerteam.chucker.api.ChuckerInterceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

private const val BASE_URL = "https://ll.thespacedevs.com/"

class RetrofitInstance(context: Context) {
    private val client = OkHttpClient.Builder()
        .addInterceptor(
            ChuckerInterceptor.Builder(context.applicationContext)
                .build()
        )
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(15, TimeUnit.SECONDS)
        .writeTimeout(15, TimeUnit.SECONDS)
        .build()

    val api: LaunchLibraryApi = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(client)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(LaunchLibraryApi::class.java)
}
