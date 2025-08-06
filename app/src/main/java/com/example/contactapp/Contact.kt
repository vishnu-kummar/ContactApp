package com.example.contactapp

import androidx.room.Entity
import androidx.room.PrimaryKey

// For room db , our first step is to create an entity class which is created below. second one is DAO and 3rd would be database.

@Entity(tableName = "contacts")
data class Contact(
    @PrimaryKey(autoGenerate = true) val id: Int,
    val image: String,
    val name:String,
    val phoneNumber:String,
    val email: String
    )
