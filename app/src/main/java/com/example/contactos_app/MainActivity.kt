package com.example.contactos_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.contactos_app.data.ContactDatabase
import com.example.contactos_app.ui.ContactViewModel
import com.example.contactos_app.ui.screens.*
import com.example.contactos_app.ui.theme.Contactos_appTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Contactos_appTheme {
                val db = ContactDatabase.getDatabase(applicationContext)
                val viewModel: ContactViewModel = viewModel {
                    ContactViewModel(db.dao)
                }

                val navController = rememberNavController()

                val contacts by viewModel.contacts.collectAsState()
                val searchQuery by viewModel.searchQuery.collectAsState()
                val selectedContact by viewModel.selectedContact.collectAsState()

                NavHost(navController = navController, startDestination = "lista") {

                    composable("lista") {
                        ContactListScreen(
                            contacts = contacts,
                            searchQuery = searchQuery,
                            onSearchChange = { query ->
                                viewModel.onSearchQueryChange(query)
                            },
                            onContactClick = { contact ->
                                viewModel.selectContact(contact)
                                navController.navigate("detalle")
                            },
                            onAddContact = {
                                viewModel.selectContact(null)
                                navController.navigate("formulario")
                            }
                        )
                    }

                    composable("detalle") {
                        selectedContact?.let { contact ->
                            ContactDetailScreen(
                                contact = contact,
                                onEdit = { navController.navigate("formulario") },
                                onDelete = {
                                    viewModel.deleteContact(contact)
                                    navController.popBackStack()
                                },
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }

                    composable("formulario") {
                        ContactFormScreen(
                            contact = selectedContact,
                            onSave = { nom, tel, corr, foto ->
                                viewModel.saveContact(nom, tel, corr, foto)
                                navController.navigate("lista") {
                                    popUpTo("lista") { inclusive = true }
                                }
                            },
                            onBack = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}