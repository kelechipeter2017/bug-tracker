package com.kelechi.bugtracker.data

import kotlinx.coroutines.flow.Flow

class IssueRepository(private val issueDao: IssueDao) {

    val allIssues: Flow<List<Issue>> = issueDao.getAllIssues()

    suspend fun addIssue(issue: Issue) = issueDao.insert(issue)

    suspend fun getIssue(id: Int): Issue? = issueDao.getIssueById(id)

    suspend fun updateIssue(issue: Issue) = issueDao.update(issue)

    suspend fun deleteIssue(issue: Issue) = issueDao.delete(issue)
}
