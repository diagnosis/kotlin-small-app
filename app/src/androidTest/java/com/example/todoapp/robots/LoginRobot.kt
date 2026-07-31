

package com.example.todoapp.robots

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import com.example.todoapp.R


class LoginRobot {

    //matchers and properties - evaluated fresh each use, cheap to build
    private val usernameField get() = onView(withId(R.id.input_username))
    private val passwordField get() = onView(withId(R.id.input_password))
    private val loginButton get() = onView(withId(R.id.btn_login))
    private val errorLabel get() = onView(withId(R.id.text_error))

    fun login(name:String, pass:String) = apply{
        usernameField.perform(typeText(name), closeSoftKeyboard())
        passwordField.perform(typeText(pass), closeSoftKeyboard())
        tapLogin()
    }

    fun tapLogin() = apply { loginButton.perform(click())}

    // -- assertions
    fun assertError(message: String) = apply {
        errorLabel.check(matches(withText(message)))
    }
    fun assertWelcome(user: String) = apply {
        onView(withId(R.id.text_welcome)).check(matches(withText("Hello, $user")))
    }
}