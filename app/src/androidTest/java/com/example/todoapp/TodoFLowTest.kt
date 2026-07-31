package com.example.todoapp

import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.todoapp.base.BaseUITest
import com.example.todoapp.robots.TaskRobot
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith


@RunWith(AndroidJUnit4::class)
class TodoFLowTest : BaseUITest<TaskActivity>(TaskActivity::class.java) {

    @Test
    fun validate_adding_task(){
        TaskRobot().addTask("buy milk").assetTaskShown("buy milk")
    }
    @Test
    fun tapping_task_marks_it_done() {

        TaskRobot().addTask("buy milk")
            .assetTaskShown("buy milk")
            .tapTask("buy milk")
            .assetTaskShown("✓ buy milk")
    }

    @Test
    fun blank_input_adds_nothing() {
        TaskRobot().tapAdd().assertActiveCount(0)
    }
}