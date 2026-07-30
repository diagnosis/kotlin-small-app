package com.example.todoapp

// CONCEPT: a sealed interface restricts implementations to this file/module, so the
// compiler knows every possible subtype and can enforce exhaustive `when` branches.
sealed interface AuthResult {

    // CONCEPT: data classes carry payload per-result (equals/hashCode/toString for free).
    data class Success(val username: String) : AuthResult

    data class Failure(val reason: String) : AuthResult

    // CONCEPT: `object` is a singleton — EmptyInput has no payload, so one shared
    // instance is enough and `is`-checks become identity checks.
    object EmptyInput : AuthResult
}

// CONCEPT: an `object` declaration makes Authenticator a thread-safe singleton with
// no ceremony; ideal for small stateless services.
object Authenticator {

    private const val VALID_USERNAME = "demo"
    private const val VALID_PASSWORD = "1234"

    fun authenticate(username: String, password: String): AuthResult {
        if (username.isBlank() || password.isBlank()) return AuthResult.EmptyInput
        return if (username == VALID_USERNAME && password == VALID_PASSWORD) {
            AuthResult.Success(username)
        } else {
            AuthResult.Failure("Invalid credentials")
        }
    }
}
