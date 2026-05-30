package com.example.todo

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import kotlinx.coroutines.launch

class Adding_Task : AppCompatActivity() {
    lateinit var btn_save: Button
    lateinit var ed_task: EditText
    lateinit var database: TaskDatabase
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_adding_task)
        supportActionBar?.hide()
        ed_task=findViewById<EditText>(R.id.title)
        btn_save=findViewById<Button>(R.id.btn_save)
        database = TaskDatabase.getDatabase(applicationContext)
        btn_save.setOnClickListener {

            val text = ed_task.text.toString()
            val desc = findViewById<EditText>(R.id.desc).text.toString()

            if (text.isNotEmpty()) {

                lifecycleScope.launch {
                    database.getTaskDao().insert(Task(title = text, description = desc))
                    finish()
                }
            }
        }
    }
}







