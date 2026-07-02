package com.route.e_commercec43gsunwed.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.route.domain.model.Result
import com.route.domain.usecases.auth.GetUserInfoUseCase
import com.route.domain.usecases.auth.LogoutUseCase
import com.route.e_commercec43gsunwed.screens.home.composable.account.AccountContract
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AccountViewModel @Inject constructor(
    private val logoutUseCase: LogoutUseCase,
    private val getUserInfoUseCase: GetUserInfoUseCase
) : ViewModel(), AccountContract.ViewModel {

    private val _states = MutableStateFlow(AccountContract.States())
    override val states: StateFlow<AccountContract.States> get() = _states

    init {
        getUserInfo()
    }

    override fun handleAction(action: AccountContract.Actions) {
        when (action) {
            is AccountContract.Actions.Logout -> logout()
        }
    }

    private fun getUserInfo() {
        viewModelScope.launch {
            getUserInfoUseCase.invoke().collect { result ->
                when (result) {
                    is Result.Success -> {
                        _states.value = _states.value.copy(
                            userName = result.data?.name ?: "",
                            userEmail = result.data?.email ?: ""
                        )
                    }
                    is Result.Error -> {}
                }
            }
        }
    }

    private fun logout() {
        viewModelScope.launch {
            _states.value = _states.value.copy(isLoading = true)
            logoutUseCase.invoke().collect { result ->
                when (result) {
                    is Result.Success -> {
                        _states.value = _states.value.copy(
                            isLoading = false,
                            isLoggedOut = true
                        )
                    }
                    is Result.Error -> {
                        _states.value = _states.value.copy(isLoading = false)
                    }
                }
            }
        }
    }
}