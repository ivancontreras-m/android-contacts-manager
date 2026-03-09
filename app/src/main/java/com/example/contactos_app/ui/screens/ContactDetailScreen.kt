package com.example.contactos_app.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.contactos_app.data.Contact
import com.example.contactos_app.ui.components.ProfileImage

@Composable
fun ContactDetailScreen(
    contact: Contact,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val azulUPP = Color(0xFF0055AA)

    var showDeleteDialog by remember { mutableStateOf(false) }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("¿Eliminar contacto?") },
            text = { Text("¿Estás seguro de que quieres borrar a ${contact.nombre}?") },
            confirmButton = {
                TextButton(onClick = {
                    onDelete()
                    showDeleteDialog = false
                }) {
                    Text("Aceptar", color = Color.Red)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) {
                    Text("No")
                }
            }
        )
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            Box(modifier = Modifier.fillMaxWidth().fillMaxHeight(0.4f).background(azulUPP))
            Box(modifier = Modifier.fillMaxWidth().fillMaxHeight().background(Color.White))
        }

        Column(modifier = Modifier.fillMaxSize()) {
            Row(
                modifier = Modifier.fillMaxWidth().statusBarsPadding().padding(horizontal = 8.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, tint = Color.White) }
                Text("Detalle del Contacto", color = Color.White, fontWeight = FontWeight.Bold)
                Row {
                    IconButton(onClick = onEdit) { Icon(Icons.Default.Edit, contentDescription = null, tint = Color.White) }

                    IconButton(onClick = { showDeleteDialog = true }) {
                        Icon(Icons.Default.Delete, contentDescription = null, tint = Color.White)
                    }
                }
            }

            Column(
                modifier = Modifier.fillMaxWidth().fillMaxHeight(0.27f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                ProfileImage(
                    photoUri = contact.photoUri,
                    nombre = contact.nombre,
                    size = 110.dp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = contact.nombre,
                    color = Color.White,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )

            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                ActionCircleDetail(Icons.Default.Phone, "Llamar") {
                    context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:${contact.telefono}")))
                }
                Spacer(modifier = Modifier.width(60.dp))
                ActionCircleDetail(Icons.Default.Email, "Correo") {
                    context.startActivity(Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:${contact.correo}")))
                }
            }

            Card(
                modifier = Modifier.padding(top = 25.dp, start = 24.dp, end = 24.dp).fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF9F9F9)),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    InfoRowDetail(label = "Teléfono", value = contact.telefono, icon = Icons.Default.Phone)
                    HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), thickness = 0.5.dp)
                    InfoRowDetail(label = "Correo", value = contact.correo, icon = Icons.Default.Email)
                }
            }
        }
    }
}

@Composable
fun InfoRowDetail(label: String, value: String, icon: ImageVector) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, tint = Color(0xFF0055AA), modifier = Modifier.size(20.dp))
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(label, style = MaterialTheme.typography.labelSmall, color = Color.Gray)
            Text(value, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
        }
    }
}

@Composable
fun ActionCircleDetail(icon: ImageVector, label: String, onClick: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Surface(
            modifier = Modifier.size(60.dp).clickable { onClick() },
            shape = CircleShape, color = Color.White, shadowElevation = 6.dp
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(icon, null, tint = Color(0xFF0055AA), modifier = Modifier.size(28.dp))
            }
        }
        Text(label, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = Color(0xFF0055AA))
    }
}