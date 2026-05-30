package com.example.todo

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Observer
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.room.Room
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    lateinit var recView: RecyclerView
    lateinit var database: TaskDatabase
    lateinit var adapter: MyAdapter
    lateinit var btn: FloatingActionButton
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        supportActionBar?.hide()
        btn = findViewById(R.id.btn_add)
        //RecyclerView
        recView = findViewById(R.id.recView)
        adapter = MyAdapter()
        recView.layoutManager = LinearLayoutManager(this)
        recView.adapter = adapter

        database = TaskDatabase.getDatabase(applicationContext)
        var data = database.getTaskDao().getAll().observe(this@MainActivity, Observer { list ->
            adapter.setData(list)
        })

      btn.setOnClickListener {
          val intent= Intent(this, Adding_Task::class.java)
          startActivity(intent)
      }
    }


}


