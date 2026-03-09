package com.example.contactos_app.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.canhub.cropper.CropImageContract
import com.canhub.cropper.CropImageContractOptions
import com.canhub.cropper.CropImageOptions
import com.canhub.cropper.CropImageView
import com.example.contactos_app.data.Contact
import android.Manifest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.ui.graphics.toArgb

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactFormScreen(
    contact: Contact? = null,
    onSave: (String, String, String, String?) -> Unit,
    onBack: () -> Unit
) {
    var nombre by remember { mutableStateOf(contact?.nombre ?: "") }
    var telefono by remember { mutableStateOf(contact?.telefono ?: "") }
    var correo by remember { mutableStateOf(contact?.correo ?: "") }
    var photoUri by remember { mutableStateOf(contact?.photoUri) }

    var nombreError by remember { mutableStateOf(false) }
    var telefonoError by remember { mutableStateOf(false) }

    val azulUPP = Color(0xFF0055AA)
    val isEmailValid = android.util.Patterns.EMAIL_ADDRESS.matcher(correo).matches() || correo.isEmpty()
    val isEditMode = contact != null

    val cropImageLauncher = rememberLauncherForActivityResult(CropImageContract()) { result ->
        if (result.isSuccessful) {
            photoUri = result.uriContent?.toString()
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            cropImageLauncher.launch(
                CropImageContractOptions(
                    uri = null,
                    cropImageOptions = CropImageOptions(
                        imageSourceIncludeGallery = true,
                        imageSourceIncludeCamera = true,
                        cropShape = CropImageView.CropShape.OVAL,
                        fixAspectRatio = true,
                        backgroundColor = Color.Black.toArgb(),
                        activityTitle = "Personalizar Perfil",
                        showProgressBar = true,
                        allowFlipping = false,
                        allowRotation = true
                    )
                )
            )
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            Box(modifier = Modifier.fillMaxWidth().fillMaxHeight(0.4f).background(azulUPP))
            Box(modifier = Modifier.fillMaxWidth().fillMaxHeight().background(Color.White))
        }

        Column(modifier = Modifier.fillMaxSize()) {
            TopAppBar(
                title = { Text(if (isEditMode) "Editar Contacto" else "Crear Contacto", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.Transparent,
                    titleContentColor = Color.White
                ),
                modifier = Modifier.statusBarsPadding()
            )

            Spacer(modifier = Modifier.height(70.dp))

            Column(
                modifier = Modifier
                    .offset(y = (-40).dp)
                    .fillMaxWidth()
                    .fillMaxHeight(0.25f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Box(
                    modifier = Modifier
                        .offset(y = (-10).dp)
                        .size(130.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.2f))
                        .clickable {
                            permissionLauncher.launch(android.Manifest.permission.CAMERA)
                        },
                    contentAlignment = Alignment.Center
                ) {
                    if (photoUri != null) {
                        AsyncImage(
                            model = photoUri,
                            contentDescription = null,
                            modifier = Modifier.fillMaxSize().clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Icon(Icons.Default.AccountCircle, null, modifier = Modifier.size(90.dp), tint = Color.White)
                    }
                }

                if (isEditMode) {
                    Text(contact?.nombre ?: "", color = Color.White, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(60.dp))

            Card(
                modifier = Modifier.padding(horizontal = 24.dp).fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(8.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    OutlinedTextField(
                        value = nombre,
                        onValueChange = { input ->
                            val filtered = input.filter { it.isLetter() || it.isWhitespace() }
                            if (filtered.length <= 50) {
                                nombre = filtered
                                nombreError = false
                            }
                        },
                        label = { Text("Nombre Completo") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        isError = nombreError || (nombre.isNotEmpty() && nombre.length < 3),
                        supportingText = {
                            if (nombreError) {
                                Text("El nombre es obligatorio", color = Color.Red)
                            } else if (nombre.isNotEmpty() && nombre.length < 3) {
                                Text("Mínimo 3 letras requeridas", color = Color.Red)
                            } else {
                                Text("${nombre.length}/50", modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.End)
                            }
                        }
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = telefono,
                        onValueChange = {
                            if (it.all { c -> c.isDigit() } && it.length <= 10) {
                                telefono = it
                                telefonoError = false
                            }
                        },
                        label = { Text("Teléfono") },
                        modifier = Modifier.fillMaxWidth(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        isError = telefonoError,
                        supportingText = { if (telefonoError) Text("Teléfono inválido (10 dígitos)", color = Color.Red) }
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = correo,
                        onValueChange = { correo = it },
                        label = { Text("Correo Electrónico") },
                        modifier = Modifier.fillMaxWidth(),
                        isError = !isEmailValid,
                        supportingText = { if (!isEmailValid) Text("Correo inválido", color = Color.Red) },
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        onClick = {
                            nombreError = nombre.isBlank() || nombre.length < 3
                            telefonoError = telefono.isBlank() || telefono.length < 10

                            if (!nombreError && !telefonoError && isEmailValid) {
                                onSave(nombre, telefono, correo, photoUri)
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = azulUPP)
                    ) {
                        Text(if (isEditMode) "Actualizar Contacto" else "Guardar Contacto", color = Color.White)
                    }
                }
            }
        }
    }
}