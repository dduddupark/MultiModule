package com.example.network

import com.example.network.model.NetworkTossMyAccountItem
import com.example.network.model.NetworkTossMyAccounts
import com.example.network.model.NetworkTossRecentSendAccountItem
import com.example.network.model.NetworkTossRecentSendAccounts
import kotlinx.coroutines.flow.Flow

interface NetworkDataSource {
    fun getMyAccounts(): Flow<List<NetworkTossMyAccountItem>>
    fun getRecentSendAccounts(): Flow<List<NetworkTossRecentSendAccountItem>>
}