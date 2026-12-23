package com.example.mynotes.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mynotes.dataclasses.AuthUiState
import com.example.mynotes.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AuthViewModel(private val repository: AuthRepository): ViewModel() {

    //mutablstateflow holds the lettest data and announce it to new subscribers but its mutable means it can change
    private val _uiState =
        MutableStateFlow(AuthUiState(isLoggedIn = repository.currentUser != null))

    //now stateflow is subscriber here holds that new data after the change hapens in mutablestateflow
   //collectAsStateWithLifecycle() listens to that StateFlow and copies each new value into a Compose State object.
   //Compose State is the thing Compose actually watches.
    // When its value changes, every Composable that read it is scheduled to recompose.
    // remember all you need is state change to draw the value on screen in jetpack compose

    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    fun login(email: String, password: String){


        if(email.isBlank() || password.isBlank()){
            _uiState.update { it.copy(errorMessage = "Email and password cannot be empty") }
            return
        }


        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            repository.signIn(email, password).onSuccess {

                _uiState.update { it.copy(isLoggedIn = true, isLoading = false) }


            }.onFailure {

                _uiState.update { it.copy(errorMessage = "Something went wrong", isLoading = false) }
            }


        }

    }

    fun signup(email: String, password: String)  {


        if(email.isBlank() || password.isBlank()){
            _uiState.update { it.copy(errorMessage = "Email and password cannot be empty") }
            return
        }


        viewModelScope.launch {

            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            repository.signUp(email, password).onSuccess {

                _uiState.update { it.copy(isLoggedIn = true, isLoading = false) }

            }.onFailure {

                _uiState.update { it.copy(errorMessage = "Something went wrong", isLoading = false)


                }

            }
        }
    }

    fun logout() {
        repository.logout()
        _uiState.update { AuthUiState(isLoggedIn = false) }
    }

    fun clearError() {
        _uiState.update { it.copy(errorMessage = null) }
    }
}