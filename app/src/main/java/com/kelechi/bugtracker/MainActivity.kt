package com.kelechi.bugtracker



import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.kelechi.bugtracker.data.IssueViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: IssueViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    IssueScreen(viewModel)
                }
            }
        }
    }
}

@Composable
fun IssueScreen(viewModel: IssueViewModel) {
    val issues by viewModel.issues.collectAsStateWithLifecycle()
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp).statusBarsPadding()) {
        Text("Bug Tracker", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(8.dp))

        OutlinedTextField(title, { title = it }, label = { Text("Title") },
            modifier = Modifier.fillMaxWidth())
        OutlinedTextField(description, { description = it },
            label = { Text("Description") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))

        Button(onClick = {
            if (title.isNotBlank()) {
                viewModel.addIssue(title, description, "MEDIUM")
                title = ""; description = ""
            }
        }) { Text("Add Issue") }

        Spacer(Modifier.height(16.dp))

        LazyColumn {
            items(issues, key = { it.id }) { issue ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(issue.title, style = MaterialTheme.typography.titleMedium)
                        Text(issue.description)
                        Text("Status: ${issue.status} | Priority: ${issue.priority}")
                        Row {
                            TextButton(onClick = {
                                val next = if (issue.status == "OPEN") "CLOSED" else "OPEN"
                                viewModel.updateIssue(issue.copy(status = next))
                            }) { Text("Toggle Status") }
                            TextButton(onClick = { viewModel.deleteIssue(issue) }) {
                                Text("Delete")
                            }
                        }
                    }
                }
            }
        }
    }
}