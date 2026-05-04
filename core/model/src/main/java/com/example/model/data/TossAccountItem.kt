package com.example.model.data

data class TossAccountItem(
    val id: String,
    val title: String,
    val accountNumber: String,
    val bankName: String? = null,
    val iconUrl: String?,
    val showInCollapsed: Boolean? = false,
    val isJustSent: Boolean = false
)
