package com.example.todoapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val usernameInput = findViewById<EditText>(R.id.input_username)
        val passwordInput = findViewById<EditText>(R.id.input_password)
        val loginButton = findViewById<Button>(R.id.btn_login)
        val errorText = findViewById<TextView>(R.id.text_error)

        loginButton.setOnClickListener {
            val result = Authenticator.authenticate(
                usernameInput.text.toString(),
                passwordInput.text.toString(),
            )

            // CONCEPT: `when` over a sealed interface is exhaustive — the compiler
            // errors if a new AuthResult subtype is added but not handled here, and
            // smart casts expose each branch's payload (e.g. result.username).
            when (result) {
                is AuthResult.Success -> {
                    errorText.visibility = View.INVISIBLE
                    startActivity(TaskActivity.newIntent(this, result.username))
                }
                is AuthResult.Failure -> {
                    errorText.text = result.reason
                    errorText.visibility = View.VISIBLE
                }
                AuthResult.EmptyInput -> {
                    errorText.text = getString(R.string.error_empty_input)
                    errorText.visibility = View.VISIBLE
                }
            }
        }
    }
}
