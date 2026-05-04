package com.example.data.model

import com.example.model.data.TossAccountItem
import com.example.network.model.NetworkTossMyAccountItem

fun NetworkTossMyAccountItem.asEntity(): TossAccountItem? {
    return if (this.id != null && this.name != null && this.accountNumber != null && this.bankName != null) {
        TossAccountItem(
            id = this.id ?: "",
            title = this.name ?: "",
            accountNumber = this.accountNumber ?: "",
            bankName = bankName,
            iconUrl = iconUrl,
            showInCollapsed = showInCollapsed
        )
    } else {
        null
    }
}