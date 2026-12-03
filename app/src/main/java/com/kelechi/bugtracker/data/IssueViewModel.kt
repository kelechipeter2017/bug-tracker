package com.kelechi.bugtracker.data

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class IssueViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = IssueRepository(
        AppDatabase.getDatabase(application).issueDao()
    )

    val issues: StateFlow<List<Issue>> = repository.allIssues
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addIssue(title: String, description: String, priority: String) {
        viewModelScope.launch {
            repository.addIssue(
                Issue(title = title, description = description,
                    priority = priority, status = "OPEN")
            )
        }
    }

    fun updateIssue(issue: Issue) {
        viewModelScope.launch { repository.updateIssue(issue) }
    }

    fun deleteIssue(issue: Issue) {
        viewModelScope.launch { repository.deleteIssue(issue) }
    }
}