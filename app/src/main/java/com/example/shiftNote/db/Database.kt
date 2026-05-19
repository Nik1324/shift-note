package com.example.shiftNote.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.shiftNote.entity.Group
import com.example.shiftNote.entity.Notification


@Database(entities = [Group::class, Notification::class], version = 1)
abstract class Database : RoomDatabase(){

    companion object {
        const val NAME = "Note_DB"
    }

    abstract fun getNotificationDao() : NotificationDao
    abstract fun getGroupDao(): GroupDao


}
