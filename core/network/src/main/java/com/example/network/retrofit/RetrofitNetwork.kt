package com.example.network.retrofit

import com.example.network.NetworkDataSource
import com.example.network.model.NetworkTossMyAccountItem
import com.example.network.model.NetworkTossMyAccounts
import com.example.network.model.NetworkTossRecentSendAccountItem
import com.example.network.model.NetworkTossRecentSendAccounts
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.json.Json
import okhttp3.Call
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.http.GET
import javax.inject.Inject
import javax.inject.Singleton

private interface RetrofitNetworkApi {
    @GET("my-accounts.json")
    suspend fun getMyAccounts(): NetworkTossMyAccounts

    @GET("recent-targets.json")
    suspend fun getRecentSendAccounts(): NetworkTossRecentSendAccounts
}

private const val BaseUrl = BuildConfig.BACKEND_URL

@Singleton
class RetrofitNetwork @Inject constructor(
    networkJson: Json,
    okhttpCallFactory: Call.Factory,
) : NetworkDataSource {

    private val networkApi = Retrofit.Builder()
        .baseUrl(BaseUrl)
        .callFactory(okhttpCallFactory)
        .addConverterFactory(
            @OptIn(ExperimentalSerializationApi::class)
            networkJson.asConverterFactory("application/json".toMediaType()),
        )
        .build()
        .create(RetrofitNetworkApi::class.java)

    override fun getMyAccounts(): Flow<List<NetworkTossMyAccountItem>> = flow {
        val response = networkApi.getMyAccounts()
        emit(response.myAccounts)
    }

    override fun getRecentSendAccounts(): Flow<List<NetworkTossRecentSendAccountItem>> = flow {
        val response = networkApi.getRecentSendAccounts()
        emit(response.recentTargets)
    }
}