package com.example.domain.model

import com.example.model.data.TossAccountItem

sealed interface SendAccountItem {

    data class MyAccount(
        val accounts: List<TossAccountItem>
    ) : SendAccountItem

    data class RecentAccount(
        val accounts: List<TossAccountItem>
    ) : SendAccountItem
}