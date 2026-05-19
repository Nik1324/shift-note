package com.example.shiftNote.presentation


import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.shiftNote.R
import com.example.shiftNote.entity.Notification

@Composable
fun EditReminderForm(
    onConfirm: () -> Unit,
    onCancel: () -> Unit,
    viewModel: MainViewModel,
    groupId: Int,
    notification: Notification,
    modifier: Modifier = Modifier
) {
    var showDeleteDialog by remember { mutableStateOf(false) }


    var title by remember { mutableStateOf(notification.title) }

    // дни недели
    var mo by remember { mutableStateOf(notification.mo) }
    var tu by remember { mutableStateOf(notification.tu) }
    var we by remember { mutableStateOf(notification.we) }
    var th by remember { mutableStateOf(notification.th) }
    var fr by remember { mutableStateOf(notification.fr) }
    var sa by remember { mutableStateOf(notification.sa) }
    var su by remember { mutableStateOf(notification.su) }

    // время
    var singleHour by remember {
        mutableStateOf(notification.time / 60)
    }
    var singleMinute by remember {
        mutableStateOf(notification.time % 60)
    }

    var showSinglePicker by remember { mutableStateOf(false) }


    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier= Modifier
                .fillMaxWidth()
        ){
            Text("Edit notification", style = MaterialTheme.typography.headlineSmall)

            IconButton(onClick = {showDeleteDialog = true }) {
                Icon(
                    painter = painterResource(R.drawable.delete_24dp_e3e3e3_fill0_wght400_grad0_opsz24),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.tertiary,
                )
            }

            if (showDeleteDialog) {
                DeleteNotifDialog(
                    viewModel = viewModel,
                    onDismiss = { showDeleteDialog = false },
                    onConfirm = {
                        showDeleteDialog = false
                        onCancel()
                    },
                    notification_id = notification.notification_id
                )
            }

        }

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Text") },
            modifier = Modifier.fillMaxWidth()
        )


        Text("Days of week")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            DayButton("Mo", mo) { mo = !mo }
            DayButton("Tu", tu) { tu = !tu }
            DayButton("We", we) { we = !we }
            DayButton("Th", th) { th = !th }
            DayButton("Fr", fr) { fr = !fr }
            DayButton("Sa", sa) { sa = !sa }
            DayButton("Su", su) { su = !su }
        }


            TimeField(
                label = "Time",
                hour = singleHour,
                minute = singleMinute,
                onClick = { showSinglePicker = true }
            )


        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            TextButton(onClick = onCancel) {
                Text("Cancel")
            }
            Button(
                onClick = {
                    if (title.isNotBlank()) {
                        val startTime: Int
                        startTime = timeToMinutes(singleHour, singleMinute)
                        viewModel.editNotification(
                            Notification(
                                notification_id = notification.notification_id,
                                group_id = groupId,
                                title = title,
                                mo = mo,
                                tu = tu,
                                we = we,
                                th = th,
                                fr = fr,
                                sa = sa,
                                su = su,
                                time = startTime
                            )
                        )

                        onConfirm()
                    }
                }
            ) {
                Text("Save")
            }

        }
    }



    if (showSinglePicker) {
        TimePickerDialog(
            initialHour = singleHour,
            initialMinute = singleMinute,
            onDismiss = { showSinglePicker = false },
            onConfirm = { h, m ->
                singleHour = h
                singleMinute = m
                showSinglePicker = false
            }
        )
    }

}

