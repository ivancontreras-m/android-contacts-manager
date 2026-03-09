package com.example.contactos_app.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.contactos_app.data.Contact
import com.example.contactos_app.data.ContactDao
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class ContactViewModel(private val dao: ContactDao) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    val contacts = _searchQuery.combine(dao.getAllContacts()) { query, list ->
        val filtered = if (query.isBlank()) list
        else list.filter {
            it.nombre.contains(query, ignoreCase = true) ||
            it.telefono.contains(query)
        }

        filtered.sortedBy { it.nombre.lowercase() }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _selectedContact = MutableStateFlow<Contact?>(null)
    val selectedContact: StateFlow<Contact?> = _selectedContact

    fun onSearchQueryChange(newQuery: String) {
        _searchQuery.value = newQuery
    }

    fun saveContact(nombre: String, telefono: String, correo: String, photoUri: String?) {
        val contact = selectedContact.value?.copy(
            nombre = nombre,
            telefono = telefono,
            correo = correo,
            photoUri = photoUri
        ) ?: Contact(nombre = nombre, telefono = telefono, correo = correo, photoUri = photoUri)

        viewModelScope.launch {
            dao.upsertContact(contact)
            _selectedContact.value = null
        }
    }

    fun selectContact(contact: Contact?) {
        _selectedContact.value = contact
    }

    fun deleteContact(contact: Contact) {
        viewModelScope.launch {
            dao.deleteContact(contact)
        }
    }
}