package com.overlordZpyxkhtnvorplimbex.bstuafterclass

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.overlordZpyxkhtnvorplimbex.bstuafterclass.components.LessonCard

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme{
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    ScheduleScreen()
                }
            }
        }
    }
}



@Composable
fun ScheduleScreen(){
    Column(modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)){
    LessonCard("10:00-11:20",
        "ООП",
        "Лекция",
        "Израилев Я.В",
        "320")
    Spacer(modifier = Modifier.height(20.dp))
    LessonCard("666",
        "ООП",
        "Практика",
        "Власик",
        "666")}
}