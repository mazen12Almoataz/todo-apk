package com.example.todoapp.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Chip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.todoapp.ui.TaskFilter
import com.example.todoapp.ui.theme.TodoAppTheme

@Composable
fun FilterChips(
    currentFilter: TaskFilter,
    onFilterChange: (TaskFilter) -> Unit
) {
    val colors = TodoAppTheme.colorScheme

    Row(
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        FilterChip(
            label = "الكل",
            filter = TaskFilter.All,
            currentFilter = currentFilter,
            onFilterChange = onFilterChange
        )

        FilterChip(
            label = "معلقة",
            filter = TaskFilter.Pending,
            currentFilter = currentFilter,
            onFilterChange = onFilterChange
        )

        FilterChip(
            label = "مكتملة",
            filter = TaskFilter.Completed,
            currentFilter = currentFilter,
            onFilterChange = onFilterChange
        )
    }
}

@Composable
fun FilterChip(
    label: String,
    filter: TaskFilter,
    currentFilter: TaskFilter,
    onFilterChange: (TaskFilter) -> Unit
) {
    val colors = TodoAppTheme.colorScheme
    val isSelected = currentFilter == filter

    Chip(
        onClick = { onFilterChange(filter) },
        modifier = Modifier.padding(vertical = 4.dp),
        selected = isSelected,
        colors = androidx.compose.material3.ChipDefaults.colors(
            selectedContainerColor = colors.primaryContainer,
            selectedContentColor = colors.onPrimaryContainer,
            unselectedContainerColor = colors.surfaceVariant,
            unselectedContentColor = colors.onSurfaceVariant
        ),
        shape = androidx.compose.foundation.shape.RoundedCornerShape(20.dp)
    ) {
        Text(
            text = label,
            style = androidx.compose.material3.Typography.labelMedium,
            fontSize = 13.sp
        )
    }
}