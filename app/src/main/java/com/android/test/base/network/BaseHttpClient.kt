package com.android.test.base.network

import android.content.Context
import android.util.Log
import androidx.multidex.BuildConfig
import com.android.test.common.api.ApiHeadersKey
import com.android.test.common.api.ApiHeadersValue
import dagger.hilt.android.qualifiers.ApplicationContext
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import java.io.IOException
import java.security.KeyManagementException
import java.security.NoSuchAlgorithmException
import java.security.UnrecoverableKeyException
import java.security.spec.InvalidKeySpecException
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton
import javax.security.cert.CertificateException


private const val TIMEOUT = 120L

@Singleton
class BaseHttpClient @Inject constructor(
    @ApplicationContext val context: Context
) {

    fun okHttpClient(): OkHttpClient {
        try {

            val okHttpClient = OkHttpClient()
                .newBuilder()
                .addInterceptor(
                    HttpLoggingInterceptor().apply {
                        level =
                            if (BuildConfig.DEBUG) HttpLoggingInterceptor.Level.BODY else HttpLoggingInterceptor.Level.BODY
                    }
                )
                .addInterceptor(authInterceptor)
                .connectTimeout(TIMEOUT, TimeUnit.SECONDS)
                .readTimeout(TIMEOUT, TimeUnit.SECONDS)
                .writeTimeout(TIMEOUT, TimeUnit.SECONDS)
                .build()

            return okHttpClient
        } catch (e: CertificateException) {
            Log.d("OK_HTTP_ISSUE", "okHttpClient: ${e.message}")
            return OkHttpClient()
        } catch (e: IOException) {
            Log.d("OK_HTTP_ISSUE", "okHttpClient:  ${e.message}")
            return OkHttpClient()
        } catch (e: NoSuchAlgorithmException) {
            Log.d("OK_HTTP_ISSUE", "okHttpClient:  ${e.message}")
            return OkHttpClient()
        } catch (e: UnrecoverableKeyException) {
            Log.d("OK_HTTP_ISSUE", "okHttpClient:  ${e.message}")
            return OkHttpClient()
        } catch (e: KeyManagementException) {
            Log.d("OK_HTTP_ISSUE", "okHttpClient:  ${e.message}")
            return OkHttpClient()
        } catch (e: InvalidKeySpecException) {
            Log.d("OK_HTTP_ISSUE", "okHttpClient:  ${e.message}")
            return OkHttpClient()
        }
    }

}


private val authInterceptor = Interceptor { chain ->

    var request = chain.request()
    val requestBuilder = request.newBuilder()
    request = requestBuilder
        .addHeader(ApiHeadersKey.CONTENT_TYPE, ApiHeadersValue.APPLICATION_JSON)
        .build()
    val response = chain.proceed(request)
    val responseBuilder = response.newBuilder()

    responseBuilder.build()
}



