package com.example.todo

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch


class MyAdapter: RecyclerView.Adapter<MyAdapter.ViewHolder>() {

    var list = ArrayList<Task>()

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val checkBox: CheckBox = itemView.findViewById(R.id.cb)
        val title: TextView = itemView.findViewById(R.id.tvTitle)
        val desc: TextView = itemView.findViewById(R.id.tvDesc)
        val btnDelete: Button = itemView.findViewById(R.id.btnDelete)
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.task_file, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return list.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val task = list[position]
        holder.title.text = task.title
        holder.desc.text = task.description
        // Checkbox
        holder.checkBox.setOnCheckedChangeListener(null)
        holder.checkBox.isChecked = false

        holder.checkBox.setOnCheckedChangeListener { _, isChecked ->
            holder.title.paint.isStrikeThruText = isChecked
        }


        holder.btnDelete.setOnClickListener {
            val context = holder.itemView.context

            val db = TaskDatabase.getDatabase(context)


            CoroutineScope(Dispatchers.IO).launch {
                db.getTaskDao().delete(task)
            }
        }
    }

        fun setData(newList: List<Task>) {
            list.clear()
            list.addAll(newList)
            notifyDataSetChanged()
        }

}