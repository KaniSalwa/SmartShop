package com.votrenom.smartshop.auth

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth

class LoginViewModel : ViewModel() {

    var state by mutableStateOf(LoginState())
        private set

    private val auth: FirebaseAuth = FirebaseAuth.getInstance()

    fun onEmailChanged(newEmail: String) {
        state = state.copy(email = newEmail)
    }

    fun onPasswordChanged(newPass: String) {
        state = state.copy(password = newPass)
    }

    fun login() {
        if (state.email.isBlank() || state.password.isBlank()) {
            state = state.copy(error = "Veuillez remplir tous les champs.")
            return
        }

        state = state.copy(isLoading = true, error = null)

        auth.signInWithEmailAndPassword(state.email, state.password)
            .addOnCompleteListener { task ->
                state = if (task.isSuccessful) {
                    state.copy(isLoading = false, isSuccess = true)
                } else {
                    state.copy(
                        isLoading = false,
                        error = task.exception?.message ?: "Erreur inconnue"
                    )
                }
            }
    }
}
