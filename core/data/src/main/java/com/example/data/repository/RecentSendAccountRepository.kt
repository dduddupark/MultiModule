package com.example.data.repository

import com.example.model.data.TossAccountItem
import kotlinx.coroutines.flow.Flow

interface RecentSendAccountRepository {
    fun getRecentSendAccounts(): Flow<List<TossAccountItem>>
}