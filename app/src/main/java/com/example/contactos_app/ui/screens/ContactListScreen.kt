package com.example.contactos_app.ui.screens

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.contactos_app.data.Contact
import com.example.contactos_app.ui.components.ProfileImage

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun ContactListScreen(
    contacts: List<Contact>,
    searchQuery: String,
    onSearchChange: (String) -> Unit,
    onContactClick: (Contact) -> Unit,
    onAddContact: () -> Unit
) {
    val azulUPP = Color(0xFF0055AA)
    val grisClaro = Color(0xFFF2F2F2)

    val grouped = contacts.groupBy { it.nombre.firstOrNull()?.uppercaseChar() ?: '?' }

    Box(modifier = Modifier.fillMaxSize().background(Color(0xFFF2F2F2))) {
        Box(modifier = Modifier.fillMaxWidth().fillMaxHeight(0.22f).background(azulUPP))

        Column(modifier = Modifier.fillMaxSize()) {
            Row(
                modifier = Modifier
                    .statusBarsPadding()
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Contactos",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.headlineMedium
                )

                IconButton(onClick = { onSearchChange("") }) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = "Refrescar",
                        tint = Color.White
                    )
                }
            }

            TextField(
                value = searchQuery,
                onValueChange = onSearchChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .clip(RoundedCornerShape(25.dp)),
                placeholder = { Text("Buscar por nombre o número...") },
                trailingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                ),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(20.dp))

            LazyColumn(modifier = Modifier.fillMaxSize()) {
                grouped.forEach { (initial, contactsInGroup) ->
                    stickyHeader {
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            color = Color.Transparent
                        ) {
                            Text(
                                text = initial.toString(),
                                modifier = Modifier.padding(
                                    start = 24.dp,
                                    top = 8.dp,
                                    bottom = 4.dp
                                ),
                                fontWeight = FontWeight.Bold,
                                color = Color.Gray
                            )
                        }
                    }
                    items(contactsInGroup) { contact ->
                        Card(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                                .fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            elevation = CardDefaults.cardElevation(2.dp)
                        ) {
                            ListItem(
                                leadingContent = { ProfileImage(photoUri = contact.photoUri, nombre = contact.nombre) },
                                headlineContent = {
                                    Text(
                                        contact.nombre,
                                        fontWeight = FontWeight.Bold
                                    )
                                },
                                supportingContent = { Text(contact.correo) },
                                modifier = Modifier.clickable { onContactClick(contact) }
                            )
                        }
                    }
                }
            }
        }

        FloatingActionButton(
            onClick = onAddContact,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(24.dp),
            containerColor = azulUPP,
            contentColor = Color.White
        ) {
            Icon(Icons.Default.Add, contentDescription = "Agregar")
        }
    }
}


@Composable
fun ProfileImageOrInitial(contact: Contact) {
    Box(
        modifier = Modifier.size(45.dp).clip(CircleShape).background(Color(0xFFE0E0E0)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = contact.nombre.firstOrNull()?.uppercase() ?: "",
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0055AA),
            style = MaterialTheme.typography.titleMedium
        )
    }
}
