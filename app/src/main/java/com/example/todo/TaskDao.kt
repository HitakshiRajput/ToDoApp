package com.example.todo

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

@Dao
interface TaskDao {

    @Query("SELECT*FROM TaskTable")
    fun getAll(): LiveData< List<Task>>

    @Insert
     suspend fun insert(task: Task)

    @Delete
    suspend fun delete(task: Task)
}