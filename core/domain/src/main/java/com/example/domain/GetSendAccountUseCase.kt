package com.example.domain

import com.example.data.repository.MyAccountRepository
import com.example.data.repository.RecentSendAccountRepository
import com.example.domain.model.SendAccountItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject

class GetSendAccountUseCase @Inject constructor(
    private val myAccountRepository: MyAccountRepository,
    private val recentSendAccountRepository: RecentSendAccountRepository
) {
    operator fun invoke(): Flow<List<SendAccountItem>> {
        return combine(
            myAccountRepository.getMyAccounts(),
            recentSendAccountRepository.getRecentSendAccounts(),
        ) { myAccounts, recentAccounts ->
            listOf(
                SendAccountItem.MyAccount(myAccounts),
                SendAccountItem.RecentAccount(recentAccounts)
            )
        }
    }
}