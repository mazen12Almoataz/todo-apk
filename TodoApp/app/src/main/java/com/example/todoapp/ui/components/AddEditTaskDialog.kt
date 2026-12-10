package com.example.todoapp.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.KeyboardType
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.todoapp.R
import com.example.todoapp.data.Task
import com.example.todoapp.ui.theme.TodoAppTheme

@Composable
fun AddEditTaskDialog(
    onDismiss: () -> Unit,
    onSave: (String, String) -> Unit,
    initialTask: Task? = null
) {
    val colors = TodoAppTheme.colorScheme
    var title by mutableStateOf(initialTask?.title ?: "")
    var description by mutableStateOf(initialTask?.description ?: "")
    val isEditing = initialTask != null

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = androidx.compose.foundation.shape.RoundedCornerShape(20.dp),
        elevation = androidx.compose.material3.CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Title
            Text(
                text = if (isEditing) "تعديل المهمة" else "إضافة مهمة جديدة",
                style = androidx.compose.material3.Typography.headlineSmall,
                color = colors.onSurface,
                fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
            )

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(vertical = 24.dp))

            // Title Field
            TextField(
                value = title,
                onValueChange = { title = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("عنوان المهمة *") },
                placeholder = { Text("مثال: شراء البقالة") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Next
                ),
                visualTransformation = VisualTransformation.None,
                colors = TextFieldDefaults.textFieldColors(
                    focusedContainerColor = colors.surface,
                    unfocusedContainerColor = colors.surfaceVariant.copy(alpha = 0.3f),
                    focusedLabelColor = colors.primary,
                    unfocusedLabelColor = colors.onSurfaceVariant,
                    cursorColor = colors.primary
                )
            )

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(vertical = 16.dp))

            // Description Field
            TextField(
                value = description,
                onValueChange = { description = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("الوصف (اختياري)") },
                placeholder = { Text("تفاصيل إضافية...") },
                singleLine = false,
                maxLines = 4,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Done
                ),
                visualTransformation = VisualTransformation.None,
                colors = TextFieldDefaults.textFieldColors(
                    focusedContainerColor = colors.surface,
                    unfocusedContainerColor = colors.surfaceVariant.copy(alpha = 0.3f),
                    focusedLabelColor = colors.primary,
                    unfocusedLabelColor = colors.onSurfaceVariant,
                    cursorColor = colors.primary
                )
            )

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(vertical = 24.dp))

            // Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = onDismiss,
                    modifier = Modifier.weight(1f),
                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                        containerColor = colors.surfaceVariant,
                        contentColor = colors.onSurfaceVariant
                    )
                ) {
                    Text("إلغاء", style = androidx.compose.material3.Typography.labelLarge)
                }

                Button(
                    onClick = {
                        if (title.trim().isNotEmpty()) {
                            onSave(title.trim(), description.trim())
                        }
                    },
                    modifier = Modifier.weight(1f),
                    enabled = title.trim().isNotEmpty(),
                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                        containerColor = colors.primary,
                        contentColor = colors.onPrimary,
                        disabledContainerColor = colors.surfaceVariant,
                        disabledContentColor = colors.onSurfaceVariant.copy(alpha = 0.5f)
                    )
                ) {
                    Text(if (isEditing) "حفظ التغييرات" else "إضافة", style = androidx.compose.material3.Typography.labelLarge)
                }
            }
        }
    }
}