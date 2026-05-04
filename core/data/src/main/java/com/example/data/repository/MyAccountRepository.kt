package com.example.data.repository

import com.example.model.data.TossAccountItem
import kotlinx.coroutines.flow.Flow

interface MyAccountRepository {
    fun getMyAccounts(): Flow<List<TossAccountItem>>
}