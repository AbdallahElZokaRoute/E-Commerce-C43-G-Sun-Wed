package com.route.e_commercec43gsunwed.screens.home.composable.account

import kotlinx.coroutines.flow.StateFlow

class AccountContract {

    data class States(
        val isLoading: Boolean = false,
        val isLoggedOut: Boolean = false,
        val userName: String = "",
        val userEmail: String = ""
    )

    sealed class Actions {
        object Logout : Actions()
    }

    interface ViewModel {
        val states: StateFlow<States>
        fun handleAction(action: Actions)
    }
}