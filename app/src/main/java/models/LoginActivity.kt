package models

class LoginActivity {
    data class LoginRequest(
        val email: String,
        val password: String
    )
}