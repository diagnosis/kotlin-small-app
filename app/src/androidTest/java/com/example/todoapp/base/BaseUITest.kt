package com.example.todoapp.base

import android.app.Activity
import androidx.test.ext.junit.rules.ActivityScenarioRule
import com.example.todoapp.InMemoryTaskRepository
import org.junit.Before
import org.junit.Rule

abstract class BaseUITest<A : Activity>(activityClass: Class<A>) {
    @get:Rule
    val rule = ActivityScenarioRule(activityClass)

    @Before
    fun resetState(){
        InMemoryTaskRepository.clear()
        rule.scenario.recreate()
    }
}