package com.example.todoapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.compose.runtime.launchedIn
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.todoapp.R
import com.example.todoapp.data.Task
import com.example.todoapp.ui.TaskFilter
import com.example.todoapp.ui.TaskViewModel
import com.example.todoapp.ui.components.AddEditTaskDialog
import com.example.todoapp.ui.components.FilterChips
import com.example.todoapp.ui.components.TaskItem
import com.example.todoapp.ui.theme.TodoAppTheme
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.material3.icons.Icons
import androidx.compose.material3.icons.filled.Add
import androidx.compose.material3.icons.filled.CheckCircle
import androidx.compose.material3.icons.filled.PendingActions
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.height
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.ColorMatrix
import kotlinx.coroutines.launch

@Composable
fun MainScreen(viewModel: TaskViewModel = viewModel()) {
    val tasks by viewModel.tasks.collectAsStateWithLifecycle()
    val filter by viewModel.filter.collectAsStateWithLifecycle()
    val errorMessage by viewModel.errorMessage.collectAsStateWithLifecycle()
    val pendingCount = viewModel.pendingCount
    val completedCount = viewModel.completedCount

    var showDialog by mutableStateOf(false)
    var editingTask by mutableStateOf<Task?>(null)
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    // Show error snackbar
    androidx.compose.runtime.LaunchedEffect(errorMessage) {
        if (errorMessage != null) {
            snackbarHostState.showSnackbar(errorMessage)
            viewModel.clearError()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "مهامي",
                        style = androidx.compose.material3.Typography.headlineSmall,
                        fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                        color = TodoAppTheme.colorScheme.onSurface
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                colors = androidx.compose.material3.TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                    titleContentColor = TodoAppTheme.colorScheme.onSurface
                )
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = {
                    editingTask = null
                    showDialog = true
                },
                icon = { Icon(Icons.Default.Add, contentDescription = "إضافة مهمة") },
                text = { Text("مهمة جديدة") },
                modifier = Modifier.padding(16.dp)
            )
        },
        floatingActionButtonPosition = androidx.compose.material3.FabPosition.End
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(0.dp)
            ) {
                // Stats Row
                StatsRow(pendingCount = pendingCount, completedCount = completedCount)

                // Filter Chips
                FilterChips(
                    currentFilter = filter,
                    onFilterChange = { viewModel.setFilter(it) }
                )

                // Task List or Empty State
                if (tasks.isEmpty()) {
                    EmptyState(filter = filter)
                } else {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(bottom = 100.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        contentPadding = androidx.compose.foundation.layout.PaddingValues(
                            horizontal = 16.dp,
                            vertical = 8.dp
                        )
                    ) {
                        items(tasks) { task ->
                            TaskItem(
                                task = task,
                                onToggle = { viewModel.toggleTaskCompletion(task) },
                                onEdit = {
                                    editingTask = task
                                    showDialog = true
                                },
                                onDelete = {
                                    viewModel.deleteTask(task)
                                    scope.launch {
                                        snackbarHostState.showSnackbar("تم حذف المهمة")
                                    }
                                }
                            )
                        }
                    }
                }
            }

            // Add/Edit Dialog
            if (showDialog) {
                AddEditTaskDialog(
                    onDismiss = {
                        showDialog = false
                        editingTask = null
                    },
                    onSave = { title, description ->
                        if (editingTask != null) {
                            viewModel.updateTask(editingTask!!, title, description)
                        } else {
                            viewModel.addTask(title, description)
                        }
                        showDialog = false
                        editingTask = null
                    },
                    initialTask = editingTask
                )
            }
        }
    }
}

@Composable
fun StatsRow(pendingCount: Int, completedCount: Int) {
    val colors = TodoAppTheme.colorScheme

    androidx.compose.foundation.layout.Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        StatCard(
            label = "معلقة",
            count = pendingCount,
            icon = Icons.Default.PendingActions,
            color = colors.secondary,
            backgroundColor = colors.secondaryContainer
        )

        StatCard(
            label = "مكتملة",
            count = completedCount,
            icon = Icons.Default.CheckCircle,
            color = Color(0xFF4CAF50),
            backgroundColor = Color(0xFFE8F5E9)
        )
    }
}

@Composable
fun StatCard(
    label: String,
    count: Int,
    icon: androidx.compose.material3.icons.filled.Icon,
    color: Color,
    backgroundColor: Color
) {
    androidx.compose.material3.Card(
        modifier = Modifier
            .weight(1f)
            .height(80.dp),
        shape = RoundedCornerShape(16.dp),
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = backgroundColor
        ),
        elevation = androidx.compose.material3.CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        androidx.compose.foundation.layout.Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            androidx.compose.foundation.layout.Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = color,
                    modifier = Modifier.size(24.dp)
                )
                Text(
                    text = count.toString(),
                    style = androidx.compose.material3.Typography.headlineSmall,
                    fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                    color = color
                )
                Text(
                    text = label,
                    style = androidx.compose.material3.Typography.labelSmall,
                    color = color.copy(alpha = 0.8f)
                )
            }
        }
    }
}

@Composable
fun EmptyState(filter: TaskFilter) {
    val colors = TodoAppTheme.colorScheme
    val (icon, message, subMessage) = when (filter) {
        TaskFilter.All -> (
            Icons.Default.CheckCircle,
            "لا توجد مهام بعد",
            "اضغط \"+\" لإضافة أول مهمة"
        )
        TaskFilter.Pending -> (
            Icons.Default.PendingActions,
            "لا توجد مهام معلقة",
            "كل المهام مكتملة! 🎉"
        )
        TaskFilter.Completed -> (
            Icons.Default.CheckCircle,
            "لا توجد مهام مكتملة",
            "أكمل بعض المهام لترىها هنا"
        )
    }

    androidx.compose.foundation.layout.Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        androidx.compose.foundation.layout.Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = "",
                tint = colors.onSurfaceVariant.copy(alpha = 0.4f),
                modifier = Modifier.size(80.dp)
            )
            androidx.compose.foundation.layout.Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = message,
                    style = androidx.compose.material3.Typography.headlineSmall,
                    color = colors.onSurfaceVariant,
                    fontWeight = androidx.compose.ui.text.font.FontWeight.Medium,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = subMessage,
                    style = androidx.compose.material3.Typography.bodyLarge,
                    color = colors.onSurfaceVariant.copy(alpha = 0.6f),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}