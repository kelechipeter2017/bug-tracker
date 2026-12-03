package com.kelechi.bugtracker.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface IssueDao {

    @Insert
    suspend fun insert(issue: Issue): Long

    @Query("SELECT * FROM issues ORDER BY created_at DESC")
    fun getAllIssues(): Flow<List<Issue>>

    @Query("SELECT * FROM issues WHERE id = :issueId")
    suspend fun getIssueById(issueId: Int): Issue?

    @Update
    suspend fun update(issue: Issue)

    @Delete
    suspend fun delete(issue: Issue)
}