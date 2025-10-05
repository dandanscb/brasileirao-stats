package br.com.brasileirao.stats.commons.network

import android.util.Base64
import okhttp3.Interceptor
import okhttp3.Response

class BasicAuthInterceptor() : Interceptor {
    private val USERNAME = "Daniel"
    private val PASSWORD = "FutAPI@2025Daniel"


    override fun intercept(chain: Interceptor.Chain): Response {
        val credentials = "$USERNAME:$PASSWORD"
        val basic = "Basic " + Base64.encodeToString(credentials.toByteArray(), Base64.NO_WRAP)
        val request = chain.request().newBuilder()
            .header("Authorization", basic)
            .build()
        return chain.proceed(request)
    }
}
