package com.example.shiftNote.entity

import android.icu.util.Calendar
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey


@Entity(
    foreignKeys = [
        ForeignKey(
            entity = Group::class,
            parentColumns = ["group_id"],
            childColumns = ["group_id"],
            onDelete = ForeignKey.CASCADE //  удалять уведомления при удалении группы
        )
    ],
    indices = [Index("group_id")]
)
data class Notification(
    @PrimaryKey(autoGenerate = true)
    var notification_id: Int = 0,
    var group_id: Int,
    var title: String = "",
    var mo: Boolean,
    var tu: Boolean,
    var we: Boolean,
    var th: Boolean,
    var fr: Boolean,
    var sa: Boolean,
    var su: Boolean,
    var time: Int,
)
fun Notification.getActiveDays(): List<Int> {
    val days = mutableListOf<Int>()
    if (mo) days.add(Calendar.MONDAY)
    if (tu) days.add(Calendar.TUESDAY)
    if (we) days.add(Calendar.WEDNESDAY)
    if (th) days.add(Calendar.THURSDAY)
    if (fr) days.add(Calendar.FRIDAY)
    if (sa) days.add(Calendar.SATURDAY)
    if (su) days.add(Calendar.SUNDAY)
    return days
}
