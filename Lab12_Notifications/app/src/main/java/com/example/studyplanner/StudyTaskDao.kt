package com.example.studyplanner

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface StudyTaskDao {

    // Choosing which rows -> I write the SQL
    @Query("SELECT * FROM study_tasks ORDER BY id")
    fun getAllTasks(): Flow<List<StudyTask>>

    // Saving one object -> Room writes the SQL
    @Insert
    suspend fun insert(task: StudyTask)

    @Update
    suspend fun update(task: StudyTask)

    @Delete
    suspend fun delete(task: StudyTask)

    // Challenge: delete many rows at once -> my own SQL
    @Query("DELETE FROM study_tasks WHERE is_done = 1")
    suspend fun deleteDone()

    // Lab 12: read once for the worker (not a Flow)
    @Query("SELECT COUNT(*) FROM study_tasks WHERE is_done = 0")
    suspend fun countUnfinished(): Int
}
