package com.example.data.repository

import com.example.data.model.asEntity
import com.example.model.data.TossAccountItem
import com.example.network.NetworkDataSource
import com.example.network.retrofit.RetrofitNetwork
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class MyAccountRepositoryImpl @Inject constructor(
    private val networkDataSource: NetworkDataSource
) : MyAccountRepository {

    override fun getMyAccounts(): Flow<List<TossAccountItem>> {
        return networkDataSource.getMyAccounts()
            .map { networkList ->
                networkList.mapNotNull { it.asEntity() }
            }
    }
}