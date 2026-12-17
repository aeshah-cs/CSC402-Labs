package com.example.studyplanner

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

// The class is now a table called study_tasks
@Entity(tableName = "study_tasks")
data class StudyTask(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,            // 0 = no id yet, Room gives the next number
    val title: String,
    val course: String,
    @ColumnInfo(name = "is_done")
    val isDone: Boolean = false
)
