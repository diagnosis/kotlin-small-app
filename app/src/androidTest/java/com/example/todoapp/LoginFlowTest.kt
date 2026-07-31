package com.example.todoapp
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.todoapp.base.BaseUITest
import com.example.todoapp.robots.LoginRobot
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class LoginFlowTest : BaseUITest<LoginActivity>(LoginActivity::class.java) {


    @Test
    fun validLogin_landsOnTaskScreen() {
        LoginRobot().login("demo", "1234").assertWelcome("demo")
    }

    @Test
    fun wrongPassword_showsError() {
        LoginRobot().login("demo", "wrong").assertError("Invalid credentials")
    }

    @Test
    fun emptyInput_showsPrompt() {
        LoginRobot().tapLogin().assertError("Enter username and password")
    }
}