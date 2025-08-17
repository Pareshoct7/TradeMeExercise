package com.example.trademetest.data.api

import com.example.trademetest.data.model.SearchResponseDto
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query
import java.util.concurrent.TimeUnit


object TradeMeOAuth {
    const val CONSUMER_KEY = "A1AC63F0332A131A78FAC304D007E7D1"
    const val CONSUMER_SECRET = "EC7F18B17A062962C6930A8AE88B16C7"
}

private fun pctEncode(s: String) =
    java.net.URLEncoder.encode(s, "UTF-8").replace("+", "%20").replace("*", "%2A")
        .replace("%7E", "~")

interface TradeMeApiService {
    @GET("listings/latest.json")
    suspend fun getLatestListings(
        @Header("Content-Type") accept: String = "application/x-www-form-urlencoded",
        @Query("oauth_consumer_key") key: String = "A1AC63F0332A131A78FAC304D007E7D1",
        @Query("oauth_signature_method") method: String = "PLAINTEXT",
        @Query("oauth_signature") sig: String = "EC7F18B17A062962C6930A8AE88B16C7&"
    ): SearchResponseDto

}

private fun getClient(): OkHttpClient {
    val interceptor = HttpLoggingInterceptor()
    interceptor.apply { interceptor.level = HttpLoggingInterceptor.Level.BODY }
    return OkHttpClient.Builder()
        .addInterceptor(OAuthPlaintextInterceptor())
        .addInterceptor(interceptor)
        .readTimeout(60, TimeUnit.SECONDS)
        .connectTimeout(60, TimeUnit.SECONDS)
        .followRedirects(true)
//        .followSslRedirects(true)
        .build()
}

object TradeMeApiFactory {
    fun create(): TradeMeApiService {
        val retrofit = Retrofit.Builder()
            .baseUrl("https://api.tmsandbox.co.nz/v1/")
            .client(getClient())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        return retrofit.create(TradeMeApiService::class.java)
    }
}


class OAuthPlaintextInterceptor : okhttp3.Interceptor {
    override fun intercept(chain: okhttp3.Interceptor.Chain): okhttp3.Response {
        java.util.UUID.randomUUID().toString().replace("-", "")
        (System.currentTimeMillis() / 1000).toString()

        val signatureRaw = "${TradeMeOAuth.CONSUMER_SECRET}&"

        val params = buildList {
            add("oauth_consumer_key" to TradeMeOAuth.CONSUMER_KEY)
            add("oauth_signature_method" to "PLAINTEXT")
            add("oauth_signature" to signatureRaw)
        }

        val authHeader = "OAuth " + params.joinToString(", ") { (k, v) ->
            """$k="${pctEncode(v)}""""
        }

        val newReq = chain.request().newBuilder()
            .header("Authorization", authHeader)
            .header("Accept", "application/json")
            .build()

        return chain.proceed(newReq)
    }
}