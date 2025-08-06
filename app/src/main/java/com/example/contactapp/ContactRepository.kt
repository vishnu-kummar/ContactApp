package com.example.contactapp
import kotlinx.coroutines.flow.Flow

class ContactRepository(private val contactDao: ContactDao) {  // it will store all your data with the help of queries

    val allContact: Flow<List<Contact>> =contactDao.getAllContacts()

    suspend fun insert(contact: Contact){
        contactDao.insert(contact)
    }
    suspend fun update(contact: Contact){
        contactDao.update(contact)
    }
    suspend fun delete(contact: Contact){
        contactDao.delete(contact)
    }



}