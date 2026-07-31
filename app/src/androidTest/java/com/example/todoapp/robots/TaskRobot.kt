package com.example.todoapp.robots

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import com.example.todoapp.R

class TaskRobot {

    fun addTask(title: String) = apply {
        onView(withId(R.id.input_task)).perform(typeText(title), closeSoftKeyboard())
        onView(withId(R.id.btn_add)).perform(click())
    }
    
    fun tapTask(title: String) = apply { 
        onView(withText(title)).perform(click())
    }
    
    fun assetTaskShown(title: String) = apply {
        onView(withText(title)).check(matches(isDisplayed()))
    }
    
    fun assertActiveCount(n: Int) = apply {
        onView(withId(R.id.text_count)).check(matches(withText("Active: $n")))
    }
    fun tapAdd() = apply {
        onView(withId(R.id.btn_add)).perform(click())
    }
}