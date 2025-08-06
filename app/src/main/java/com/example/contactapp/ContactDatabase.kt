package com.example.contactapp

import androidx.room.Database
import androidx.room.RoomDatabase

// In this database we will initialize the room database but in repository we will store all the data

// abstract class as it will mostly used to extend or implement abstract method (AbstractMethod:function with no body)
@Database(entities = [Contact::class], version = 1, exportSchema = false)
abstract class ContactDatabase: RoomDatabase() {

    abstract fun contactDao(): ContactDao


}