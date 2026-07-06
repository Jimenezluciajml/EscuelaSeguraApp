/**
 * Escuela Segura APP - Jefatura Distrital San Miguel
 * 
 * Proyecto: Sistema de Gestión de Higiene y Seguridad Escolar
 * Autoría: J.V.E.S.
 * Fecha: 2024
 */

package com.escuelaseguraapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Apartment
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.FileDownload
import androidx.compose.material.icons.filled.Help
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.PlayCircleOutline
import androidx.compose.material.icons.filled.Publish
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.SupervisorAccount
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.UploadFile
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.escuelaseguraapp.ui.theme.EscuelaSeguraAPPTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EscuelaSeguraAPPTheme {
                var currentScreen by remember { mutableStateOf("login") }
                
                when (currentScreen) {
                    "login" -> LoginScreen(
                        onLoginSuccess = { role -> 
                            currentScreen = when(role) {
                                "Directivo" -> "admin_dashboard"
                                "Personal" -> "personal_dashboard"
                                else -> "student_dashboard"
                            }
                        },
                        onNavigateToRegister = { currentScreen = "register" }
                    )
                    "register" -> RegisterScreen(
                        onNavigateToLogin = { currentScreen = "login" }
                    )
                    "student_dashboard" -> StudentDashboard(
                        onLogout = { currentScreen = "login" }
                    )
                    "admin_dashboard" -> AdminDashboard(
                        onLogout = { currentScreen = "login" }
                    )
                    "personal_dashboard" -> PersonalDashboard(
                        onLogout = { currentScreen = "login" }
                    )
                }
            }
        }
    }
}

@Composable
fun AuthHeader() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .border(1.dp, Color.White.copy(alpha = 0.5f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Security,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(20.dp)
            )
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(
                text = "PROVINCIA DE BUENOS AIRES",
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White.copy(alpha = 0.8f)
            )
            Text(
                text = "Jefatura Distrital San Miguel",
                fontSize = 16.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White
            )
        }
    }
}

@Composable
fun LoginScreen(onLoginSuccess: (String) -> Unit, onNavigateToRegister: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var rememberMe by remember { mutableStateOf(false) }
    var selectedRole by remember { mutableStateOf("Estudiante") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFF1B3A6B), Color(0xFFF5F5F5)),
                    startY = 0f,
                    endY = 1200f
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AuthHeader()
            
            Spacer(modifier = Modifier.height(12.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .shadow(16.dp, RoundedCornerShape(24.dp)),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Logo central (Imagen proporcionada)
                    Box(
                        modifier = Modifier
                            .size(100.dp)
                            .clip(RoundedCornerShape(16.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        // Intentar cargar la imagen si existe, sino usar un placeholder estilizado
                        val logoPainter = painterResource(id = android.R.drawable.ic_menu_report_image) // Cambiar por R.drawable.logo_app cuando esté el archivo
                        Image(
                            painter = logoPainter,
                            contentDescription = "Logo Escuelas Seguras",
                            modifier = Modifier.fillMaxSize()
                        )
                        // Superposición del escudo si la imagen es solo el fondo o placeholder
                        Icon(
                            imageVector = Icons.Default.Security,
                            contentDescription = null,
                            tint = Color(0xFF1B3A6B).copy(alpha = 0.2f),
                            modifier = Modifier.size(64.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "ESCUELAS",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Black,
                        color = Color(0xFF1B3A6B),
                        letterSpacing = 2.sp
                    )
                    Text(
                        text = "— SEGURAS —",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF2563EB)
                    )
                    
                    Spacer(modifier = Modifier.height(32.dp))

                    // Field: Role Selector (for demo purposes)
                    Text(
                        text = "ROL DE ACCESO (DEMO)",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.DarkGray,
                        modifier = Modifier.align(Alignment.Start)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        val roles = listOf("Estudiante", "Personal", "Directivo")
                        roles.forEach { role ->
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(if (selectedRole == role) Color(0xFFE3F2FD) else Color.Transparent)
                                    .clickable { selectedRole = role }
                                    .padding(horizontal = 12.dp, vertical = 6.dp)
                            ) {
                                Text(
                                    text = role,
                                    fontSize = 12.sp,
                                    color = if (selectedRole == role) Color(0xFF2563EB) else Color.Gray,
                                    fontWeight = if (selectedRole == role) FontWeight.Bold else FontWeight.Normal
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // Field: Email
                    Text(
                        text = "CORREO ELECTRÓNICO",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.DarkGray,
                        modifier = Modifier.align(Alignment.Start)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        placeholder = { Text("nombre@ejemplo.com", color = Color.LightGray) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFF2563EB),
                            unfocusedBorderColor = Color(0xFFE0E0E0),
                            unfocusedContainerColor = Color(0xFFF8F9FA),
                            focusedContainerColor = Color(0xFFF8F9FA)
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Field: Password
                    Text(
                        text = "CONTRASEÑA",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.DarkGray,
                        modifier = Modifier.align(Alignment.Start)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        placeholder = { Text("••••••••", color = Color.LightGray) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        trailingIcon = {
                            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                Icon(
                                    imageVector = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                                    contentDescription = null,
                                    tint = Color.Gray
                                )
                            }
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFF2563EB),
                            unfocusedBorderColor = Color(0xFFE0E0E0),
                            unfocusedContainerColor = Color(0xFFF8F9FA),
                            focusedContainerColor = Color(0xFFF8F9FA)
                        )
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(
                                checked = rememberMe,
                                onCheckedChange = { rememberMe = it },
                                colors = CheckboxDefaults.colors(checkedColor = Color(0xFF2563EB))
                            )
                            Text(text = "Recordarme", fontSize = 13.sp, color = Color.Gray)
                        }
                        Text(
                            text = "¿Olvidaste tu contraseña?",
                            fontSize = 13.sp,
                            color = Color(0xFF2563EB),
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.clickable { }
                        )
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    // Login Button with Gradient
                    Button(
                        onClick = { onLoginSuccess(selectedRole) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .shadow(8.dp, RoundedCornerShape(16.dp)),
                        contentPadding = PaddingValues(),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    brush = Brush.horizontalGradient(
                                        colors = listOf(Color(0xFF1B3A6B), Color(0xFF2563EB))
                                    )
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("Ingresar", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 18.sp)
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))
                    
                    // Logo Provincia Buenos Aires
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(modifier = Modifier.size(24.dp).background(Color(0xFFE91E63), RoundedCornerShape(4.dp))) // Placeholder mapa rosa
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text("GOBIERNO DE LA PROVINCIA DE", fontSize = 8.sp, color = Color.Gray, fontWeight = FontWeight.Bold)
                            Text("BUENOS AIRES", fontSize = 12.sp, color = Color(0xFF1B3A6B), fontWeight = FontWeight.ExtraBold)
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))
                    
                    HorizontalDivider(color = Color(0xFFF1F1F1))
                    
                    Spacer(modifier = Modifier.height(16.dp))

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = "¿No tenés cuenta? ", color = Color.Gray, fontSize = 14.sp)
                        Text(
                            text = "Solicitá acceso",
                            color = Color(0xFF2563EB),
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            modifier = Modifier.clickable { onNavigateToRegister() }
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            Text(
                text = "Sistema de Gestión — Higiene y Seguridad Escolar",
                fontSize = 11.sp,
                color = Color.White.copy(alpha = 0.5f),
                modifier = Modifier.padding(bottom = 24.dp)
            )
        }
    }
}

@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(onNavigateToLogin: () -> Unit) {
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var expanded by remember { mutableStateOf(false) }
    var selectedRole by remember { mutableStateOf("Seleccioná tu rol") }
    var isSuccess by remember { mutableStateOf(false) }
    val roles = listOf("Profesor", "Estudiante", "Personal")

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFF1B3A6B), Color(0xFFF5F5F5)),
                    startY = 0f,
                    endY = 1200f
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AuthHeader()
            
            Spacer(modifier = Modifier.height(20.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .shadow(16.dp, RoundedCornerShape(24.dp)),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .background(
                                brush = Brush.verticalGradient(
                                    colors = listOf(Color(0xFF1B3A6B), Color(0xFF2563EB))
                                ),
                                shape = RoundedCornerShape(16.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Security,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(32.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Text(
                        text = "Solicitud de Acceso",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1B3A6B)
                    )
                    Text(
                        text = "Seguridad e Higiene Escolar",
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                    
                    if (isSuccess) {
                        Spacer(modifier = Modifier.height(32.dp))
                        Card(
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF2E7D32))
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(
                                    text = "Solicitud enviada correctamente. El administrador la revisará pronto.",
                                    fontSize = 14.sp,
                                    color = Color(0xFF2E7D32),
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(32.dp))
                    } else {
                        Spacer(modifier = Modifier.height(32.dp))

                        Row(modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = "NOMBRE/S", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.DarkGray)
                                Spacer(modifier = Modifier.height(8.dp))
                                OutlinedTextField(
                                    value = firstName,
                                    onValueChange = { firstName = it },
                                    placeholder = { Text("Ej: María", color = Color.LightGray) },
                                    shape = RoundedCornerShape(12.dp),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        unfocusedBorderColor = Color(0xFFE0E0E0),
                                        unfocusedContainerColor = Color(0xFFF8F9FA)
                                    )
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = "APELLIDO/S", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.DarkGray)
                                Spacer(modifier = Modifier.height(8.dp))
                                OutlinedTextField(
                                    value = lastName,
                                    onValueChange = { lastName = it },
                                    placeholder = { Text("Ej: González", color = Color.LightGray) },
                                    shape = RoundedCornerShape(12.dp),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        unfocusedBorderColor = Color(0xFFE0E0E0),
                                        unfocusedContainerColor = Color(0xFFF8F9FA)
                                    )
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "CORREO ELECTRÓNICO",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.DarkGray,
                            modifier = Modifier.align(Alignment.Start)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedTextField(
                            value = email,
                            onValueChange = { email = it },
                            placeholder = { Text("nombre@ejemplo.com", color = Color.LightGray) },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                unfocusedBorderColor = Color(0xFFE0E0E0),
                                unfocusedContainerColor = Color(0xFFF8F9FA)
                            )
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "CONTRASEÑA",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.DarkGray,
                            modifier = Modifier.align(Alignment.Start)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedTextField(
                            value = password,
                            onValueChange = { password = it },
                            placeholder = { Text("••••••••", color = Color.LightGray) },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                            trailingIcon = {
                                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                    Icon(
                                        imageVector = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                                        contentDescription = null,
                                        tint = Color.Gray
                                    )
                                }
                            },
                            colors = OutlinedTextFieldDefaults.colors(
                                unfocusedBorderColor = Color(0xFFE0E0E0),
                                unfocusedContainerColor = Color(0xFFF8F9FA)
                            )
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "ROL",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.DarkGray,
                            modifier = Modifier.align(Alignment.Start)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        ExposedDropdownMenuBox(
                            expanded = expanded,
                            onExpandedChange = { expanded = !expanded },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            OutlinedTextField(
                                value = selectedRole,
                                onValueChange = {},
                                readOnly = true,
                                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                                modifier = Modifier.menuAnchor().fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                colors = OutlinedTextFieldDefaults.colors(
                                    unfocusedBorderColor = Color(0xFFE0E0E0),
                                    unfocusedContainerColor = Color(0xFFF8F9FA)
                                )
                            )
                            ExposedDropdownMenu(
                                expanded = expanded,
                                onDismissRequest = { expanded = false }
                            ) {
                                roles.forEach { role ->
                                    DropdownMenuItem(
                                        text = { Text(role) },
                                        onClick = {
                                            selectedRole = role
                                            expanded = false
                                        }
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(32.dp))

                        Button(
                            onClick = { isSuccess = true },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp)
                                .shadow(8.dp, RoundedCornerShape(16.dp)),
                            contentPadding = PaddingValues(),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent)
                        ) {
                            Box(
                                modifier = Modifier.fillMaxSize().background(
                                    brush = Brush.horizontalGradient(
                                        colors = listOf(Color(0xFF1B3A6B), Color(0xFF2563EB))
                                    )
                                ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("Enviar solicitud", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 18.sp)
                            }
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(24.dp))
                    HorizontalDivider(color = Color(0xFFF1F1F1))
                    Spacer(modifier = Modifier.height(24.dp))

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = "¿Ya tenés cuenta? ", color = Color.Gray, fontSize = 14.sp)
                        Text(
                            text = "Iniciá sesión",
                            color = Color(0xFF2563EB),
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            modifier = Modifier.clickable { onNavigateToLogin() }
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            Text(
                text = "Sistema de Gestión — Higiene y Seguridad Escolar",
                fontSize = 11.sp,
                color = Color.White.copy(alpha = 0.5f),
                modifier = Modifier.padding(bottom = 24.dp)
            )
        }
    }
}

@Composable
fun StudentDashboard(onLogout: () -> Unit) {
    val pagerState = rememberPagerState(pageCount = { 4 })
    val coroutineScope = rememberCoroutineScope()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFF1B3A6B), Color(0xFFF5F5F5)),
                    startY = 0f,
                    endY = 800f
                )
            )
    ) {
        Scaffold(
            topBar = {
                FixedHeader(onLogout = onLogout)
            },
            bottomBar = {
                BottomNavigationBarPlaceholder()
            },
            containerColor = Color.Transparent // Permitir ver el gradiente del Box
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
            ) {
                NavigationBarHorizontal(
                    selectedPageIndex = pagerState.currentPage,
                    onSectionClick = { index ->
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(index)
                        }
                    }
                )
                
                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier.fillMaxSize(),
                    verticalAlignment = Alignment.Top,
                    pageSpacing = 0.dp
                ) { page ->
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(top = 0.dp, bottom = 32.dp)
                    ) {
                        when (page) {
                            0 -> item { EmergencyModule() }
                            1 -> item { ResourcesModule() }
                            2 -> item { ProtocolModule() }
                            3 -> item { ContactosModule() }
                        }
                        item { Footer() }
                    }
                }
            }
        }
    }
}

@Composable
fun PersonalDashboard(onLogout: () -> Unit) {
    var showReportModal by remember { mutableStateOf(false) }
    val pagerState = rememberPagerState(pageCount = { 4 })
    val coroutineScope = rememberCoroutineScope()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFF1B3A6B), Color(0xFFF5F5F5)),
                    startY = 0f,
                    endY = 800f
                )
            )
    ) {
        Scaffold(
            topBar = {
                FixedHeader(onLogout = onLogout, userName = "Carlos López", roleName = "Personal")
            },
            bottomBar = {
                BottomNavigationBarPlaceholder()
            },
            floatingActionButton = {
                ExtendedFloatingActionButton(
                    onClick = { showReportModal = true },
                    containerColor = Color(0xFF0A3771),
                    contentColor = Color.White,
                    shape = RoundedCornerShape(50.dp),
                    elevation = FloatingActionButtonDefaults.elevation(8.dp),
                    icon = { Icon(Icons.Default.Warning, contentDescription = null) },
                    text = { Text("Reportar novedad", fontWeight = FontWeight.Bold) }
                )
            },
            containerColor = Color.Transparent
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
            ) {
                NavigationBarHorizontal(
                    selectedPageIndex = pagerState.currentPage,
                    onSectionClick = { index ->
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(index)
                        }
                    }
                )
                
                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier.fillMaxSize(),
                    verticalAlignment = Alignment.Top,
                    pageSpacing = 0.dp
                ) { page ->
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(top = 0.dp, bottom = 80.dp) // Space for FAB
                    ) {
                        when (page) {
                            0 -> item { EmergencyModule() }
                            1 -> item { ResourcesModule() }
                            2 -> item { ProtocolModule() }
                            3 -> item { ContactosModule() }
                        }
                        item { Footer() }
                    }
                }
            }
        }

        if (showReportModal) {
            ReportModal(onDismiss = { showReportModal = false })
        }
    }
}

@Composable
fun ReportModal(onDismiss: () -> Unit) {
    var sector by remember { mutableStateOf("Cocina") }
    var type by remember { mutableStateOf("Mantenimiento") }
    var priority by remember { mutableStateOf("Media") }
    var description by remember { mutableStateOf("") }
    var hasPhoto by remember { mutableStateOf(false) }
    var hasLocation by remember { mutableStateOf(false) }
    
    val scrollState = rememberScrollState()

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .shadow(24.dp, RoundedCornerShape(20.dp)),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(
                modifier = Modifier
                    .padding(24.dp)
                    .verticalScroll(scrollState)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Warning, contentDescription = null, tint = Color(0xFF0A3771))
                    Spacer(modifier = Modifier.width(12.dp))
                    Text("Reportar Novedad", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0A3771))
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                Text("Sector del establecimiento", fontSize = 14.sp, fontWeight = FontWeight.Medium)
                OutlinedTextField(
                    value = sector,
                    onValueChange = { sector = it },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color(0xFF0A3771))
                )

                Spacer(modifier = Modifier.height(16.dp))
                
                Text("Tipo de novedad", fontSize = 14.sp, fontWeight = FontWeight.Medium)
                OutlinedTextField(
                    value = type,
                    onValueChange = { type = it },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color(0xFF0A3771))
                )

                Spacer(modifier = Modifier.height(16.dp))
                
                Text("Prioridad", fontSize = 14.sp, fontWeight = FontWeight.Medium)
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Baja", "Media", "Alta").forEach { p ->
                        val isSelected = priority == p
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(40.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (isSelected) Color(0xFF0A3771) else Color(0xFFF1F5F9))
                                .clickable { priority = p },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(p, color = if (isSelected) Color.White else Color.Gray, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                
                Text("Descripción", fontSize = 14.sp, fontWeight = FontWeight.Medium)
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    modifier = Modifier.fillMaxWidth().height(100.dp),
                    shape = RoundedCornerShape(12.dp),
                    placeholder = { Text("Describe lo sucedido...") },
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color(0xFF0A3771))
                )

                Spacer(modifier = Modifier.height(20.dp))
                
                Text("Evidencia y Ubicación", fontSize = 14.sp, fontWeight = FontWeight.Medium)
                Spacer(modifier = Modifier.height(8.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    // Botón Foto
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(64.dp)
                            .border(1.dp, if(hasPhoto) Color(0xFF4CAF50) else Color.LightGray, RoundedCornerShape(12.dp))
                            .background(if(hasPhoto) Color(0xFFE8F5E9) else Color.Transparent)
                            .clickable { hasPhoto = !hasPhoto },
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                if(hasPhoto) Icons.Default.CheckCircle else Icons.Default.CameraAlt, 
                                contentDescription = null, 
                                tint = if(hasPhoto) Color(0xFF2E7D32) else Color.Gray,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(if(hasPhoto) "Foto añadida" else "Tomar foto", fontSize = 10.sp, color = if(hasPhoto) Color(0xFF2E7D32) else Color.Gray)
                        }
                    }
                    // Botón Ubicación
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(64.dp)
                            .border(1.dp, if(hasLocation) Color(0xFF2196F3) else Color.LightGray, RoundedCornerShape(12.dp))
                            .background(if(hasLocation) Color(0xFFE3F2FD) else Color.Transparent)
                            .clickable { hasLocation = !hasLocation },
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                if(hasLocation) Icons.Default.MyLocation else Icons.Default.LocationOn, 
                                contentDescription = null, 
                                tint = if(hasLocation) Color(0xFF1565C0) else Color.Gray,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(if(hasLocation) "GPS Activo" else "Mi ubicación", fontSize = 10.sp, color = if(hasLocation) Color(0xFF1565C0) else Color.Gray)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0A3771)),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
                ) {
                    Text("Guardar reporte", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }
            }
        }
    }
}

@Composable
fun AdminDashboard(onLogout: () -> Unit) {
    val pagerState = rememberPagerState(pageCount = { 4 })
    val coroutineScope = rememberCoroutineScope()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFF1B3A6B), Color(0xFFF5F5F5)),
                    startY = 0f,
                    endY = 800f
                )
            )
    ) {
        Scaffold(
            topBar = {
                AdminHeader(onLogout = onLogout)
            },
            bottomBar = {
                AdminBottomBar()
            },
            containerColor = Color.Transparent
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
            ) {
                AdminHorizontalNav(
                    selectedPageIndex = pagerState.currentPage,
                    onSectionClick = { index ->
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(index)
                        }
                    }
                )
                
                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier.fillMaxSize(),
                    verticalAlignment = Alignment.Top
                ) { page ->
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(bottom = 32.dp)
                    ) {
                        when (page) {
                            0 -> item { AdminInicioView() }
                            1 -> item { AdminPlanosView() }
                            2 -> item { AdminContactosView() }
                            3 -> item { AdminProtocolosView() }
                        }
                        item { Footer() }
                    }
                }
            }
        }
    }
}

@Composable
fun AdminInicioView() {
    Column(modifier = Modifier.padding(16.dp)) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text("Panel de Control", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFF1B3A6B))
                Text("Resumen del contenido publicado en la plataforma.", fontSize = 13.sp, color = Color.Gray)
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            AdminStatCard(modifier = Modifier.weight(1f), icon = Icons.Default.Map, value = "Cargado", label = "Plano de evacuación", isStatus = true)
            AdminStatCard(modifier = Modifier.weight(1f), icon = Icons.Default.Assignment, value = "5", label = "Protocolos")
        }
        Spacer(modifier = Modifier.height(12.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            AdminStatCard(modifier = Modifier.weight(1f), icon = Icons.Default.Book, value = "3", label = "Recursos")
            AdminStatCard(modifier = Modifier.weight(1f), icon = Icons.Default.Phone, value = "5", label = "Contactos")
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text("ACTIVIDAD RECIENTE", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.LightGray)
                Spacer(modifier = Modifier.height(16.dp))
                
                val activity = listOf(
                    Triple("Protocolo de Incendio actualizado", "Hace 2 h", Color(0xFF2563EB)),
                    Triple("Nueva solicitud: M. Torres", "Hace 5 h", Color(0xFF10B981)),
                    Triple("Recurso de RCP publicado", "Ayer", Color(0xFF2563EB)),
                    Triple("Plano de evacuación reemplazado", "Hace 3 días", Color(0xFFF59E0B))
                )
                
                activity.forEach { (text, time, dotColor) ->
                    Row(verticalAlignment = Alignment.Top, modifier = Modifier.padding(vertical = 8.dp)) {
                        Box(modifier = Modifier.padding(top = 6.dp).size(8.dp).clip(CircleShape).background(dotColor))
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(text, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1E293B))
                            Text(time, fontSize = 12.sp, color = Color.Gray)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AdminStatCard(modifier: Modifier = Modifier, icon: ImageVector, value: String, label: String, isStatus: Boolean = false) {
    Card(
        modifier = modifier.height(130.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(modifier = Modifier.size(44.dp).clip(CircleShape).background(Color(0xFFF1F5F9)), contentAlignment = Alignment.Center) {
                Icon(icon, contentDescription = null, tint = Color(0xFF1B3A6B), modifier = Modifier.size(24.dp))
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (isStatus) {
                    Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF10B981), modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                }
                Text(value, fontSize = 24.sp, fontWeight = FontWeight.Black, color = if (isStatus) Color(0xFF10B981) else Color(0xFF1E293B))
            }
            Text(label, fontSize = 11.sp, color = Color.Gray, textAlign = TextAlign.Center)
        }
    }
}

@Composable
fun AdminPlanosView() {
    Column(modifier = Modifier.padding(16.dp)) {
        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Map, contentDescription = null, tint = Color(0xFF1B3A6B))
                    Spacer(modifier = Modifier.width(12.dp))
                    Text("Planos de Evacuación", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1B3A6B))
                }
                Text("El plano guardado se muestra en la vista del estudiante.", fontSize = 13.sp, color = Color.Gray)
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text("PLANO ACTUAL", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.LightGray)
                Spacer(modifier = Modifier.height(16.dp))
                Box(
                    modifier = Modifier.fillMaxWidth().height(140.dp).clip(RoundedCornerShape(12.dp)).background(Color(0xFFF1F5F9)),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Default.Description, contentDescription = null, modifier = Modifier.size(40.dp), tint = Color.Gray)
                        Text("plano-evacuacion-2024.pdf", fontWeight = FontWeight.Bold, color = Color(0xFF1B3A6B))
                        Box(modifier = Modifier.padding(top = 8.dp).clip(CircleShape).background(Color(0xFFDCFCE7)).padding(horizontal = 12.dp, vertical = 4.dp)) {
                            Text("Publicado", color = Color(0xFF166534), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    TextButton(onClick = {}, modifier = Modifier.weight(1f).border(1.dp, Color.LightGray, RoundedCornerShape(8.dp))) {
                        Icon(Icons.Default.Visibility, contentDescription = null, modifier = Modifier.size(18.dp), tint = Color.Gray)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Previsualizar", color = Color.Gray)
                    }
                    TextButton(onClick = {}, modifier = Modifier.weight(1f).border(1.dp, Color(0xFFFFEBEE), RoundedCornerShape(8.dp))) {
                        Icon(Icons.Default.Delete, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color(0xFFD32F2F))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Eliminar", color = Color.Gray)
                    }
                }
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text("REEMPLAZAR PLANO", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.LightGray)
                Spacer(modifier = Modifier.height(16.dp))
                Box(
                    modifier = Modifier.fillMaxWidth().height(80.dp).border(1.dp, Color.LightGray, RoundedCornerShape(12.dp)).clickable { },
                    contentAlignment = Alignment.Center
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.UploadFile, contentDescription = null, tint = Color(0xFF2563EB))
                        Spacer(modifier = Modifier.width(12.dp))
                        Text("Seleccionar archivo PDF", color = Color(0xFF2563EB), fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
fun AdminContactosView() {
    Column(modifier = Modifier.padding(16.dp)) {
        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
            Row(modifier = Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Phone, contentDescription = null, tint = Color(0xFF1B3A6B))
                        Spacer(modifier = Modifier.width(12.dp))
                        Text("Contactos de Emergencia", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1B3A6B))
                    }
                    Text("Gestioná los contactos visibles para los estudiantes.", fontSize = 13.sp, color = Color.Gray)
                }
                Button(onClick = {}, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B3A6B)), shape = RoundedCornerShape(20.dp)) {
                    Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Agregar", fontSize = 12.sp)
                }
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
            val contacts = listOf("Bomberos" to "100", "Emergencias Médicas" to "107", "Policía" to "911", "Defensa Civil" to "103", "Dirección del Establecimiento" to "4664-1234")
            Column(modifier = Modifier.padding(8.dp)) {
                contacts.forEach { (name, num) ->
                    Row(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(modifier = Modifier.size(36.dp).clip(CircleShape).background(Color(0xFFF1F5F9)), contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.Phone, contentDescription = null, modifier = Modifier.size(18.dp), tint = Color(0xFF1B3A6B))
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(name, fontWeight = FontWeight.Bold, color = Color(0xFF1E293B))
                            Text(num, color = Color(0xFF2563EB), fontSize = 13.sp)
                        }
                        IconButton(onClick = {}, modifier = Modifier.size(32.dp).border(1.dp, Color.LightGray, CircleShape)) {
                            Icon(Icons.Default.Edit, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color.Gray)
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        IconButton(onClick = {}, modifier = Modifier.size(32.dp).border(1.dp, Color(0xFFFFEBEE), CircleShape)) {
                            Icon(Icons.Default.Delete, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color(0xFFD32F2F))
                        }
                    }
                    HorizontalDivider(color = Color(0xFFF1F5F9))
                }
            }
        }
    }
}

@Composable
fun AdminProtocolosView() {
    Column(modifier = Modifier.padding(16.dp)) {
        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
            Row(modifier = Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Assignment, contentDescription = null, tint = Color(0xFF1B3A6B))
                        Spacer(modifier = Modifier.width(12.dp))
                        Text("Protocolos Vigentes", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1B3A6B))
                    }
                    Text("Agregá, editá o eliminá protocolos de emergencia.", fontSize = 13.sp, color = Color.Gray)
                }
                Button(onClick = {}, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B3A6B)), shape = RoundedCornerShape(20.dp)) {
                    Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Agregar", fontSize = 12.sp)
                }
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        val protocols = listOf("Protocolo de Incendio", "Emergencia Médica y RCP", "Sismo", "Fuga de Gas")
        protocols.forEach { title ->
            Card(modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp), shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(modifier = Modifier.size(40.dp).clip(RoundedCornerShape(8.dp)).background(Color(0xFFF1F5F9)), contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.Assignment, contentDescription = null, tint = Color(0xFF1B3A6B))
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text(title, fontWeight = FontWeight.Bold, color = Color(0xFF1E293B))
                            Text("PDF: ${title.lowercase().replace(" ", "_")}.pdf", color = Color(0xFF2563EB), fontSize = 12.sp)
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                        TextButton(onClick = {}, modifier = Modifier.border(1.dp, Color.LightGray, RoundedCornerShape(8.dp))) {
                            Icon(Icons.Default.Edit, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color.Gray)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Editar", color = Color.Gray)
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        TextButton(onClick = {}, modifier = Modifier.border(1.dp, Color(0xFFFFEBEE), RoundedCornerShape(8.dp))) {
                            Icon(Icons.Default.Delete, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color(0xFFD32F2F))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Eliminar", color = Color.Gray)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AdminBottomBar() {
    NavigationBar(
        containerColor = Color.White, 
        tonalElevation = 8.dp, 
        modifier = Modifier.navigationBarsPadding().height(64.dp)
    ) {
        val items = listOf("Panel" to Icons.Default.SupervisorAccount, "Alertas" to Icons.Default.Notifications, "Publicar" to Icons.Default.Publish, "Config." to Icons.Default.Settings)
        items.forEach { (label, icon) ->
            NavigationBarItem(
                selected = label == "Panel",
                onClick = {},
                icon = { Icon(icon, contentDescription = label) },
                label = { Text(label, fontSize = 10.sp) },
                colors = NavigationBarItemDefaults.colors(selectedIconColor = Color(0xFF1B3A6B), indicatorColor = Color(0xFFE3F2FD))
            )
        }
    }
}

@Composable
fun AdminHeader(onLogout: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .height(64.dp)
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Logo Izquierda
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(32.dp).border(1.dp, Color.White.copy(alpha = 0.5f), CircleShape), contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.Security, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text("PCIA. DE BUENOS AIRES", fontSize = 8.sp, fontWeight = FontWeight.Bold, color = Color.White.copy(alpha = 0.8f))
                    Text("Jefatura Distrital San Miguel", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }
            }

            // Acciones Derecha (Badge + Logout)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.clip(CircleShape).background(Color(0xFFFEF3C7)).padding(horizontal = 8.dp, vertical = 2.dp)) {
                    Text("ADMIN", color = Color(0xFF92400E), fontSize = 10.sp, fontWeight = FontWeight.ExtraBold)
                }
                Spacer(modifier = Modifier.width(8.dp))
                IconButton(
                    onClick = onLogout,
                    modifier = Modifier.size(36.dp).background(Color.White.copy(alpha = 0.2f), RoundedCornerShape(8.dp))
                ) {
                    Icon(Icons.Default.Logout, contentDescription = "Salir", modifier = Modifier.size(18.dp), tint = Color.White)
                }
            }
        }
    }
}

@Composable
fun AdminHorizontalNav(selectedPageIndex: Int, onSectionClick: (Int) -> Unit) {
    val sections = listOf("Inicio" to Icons.Default.Home, "Planos" to Icons.Default.Map, "Contactos" to Icons.Default.Phone, "Protocolos" to Icons.Default.Assignment)
    
    Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
        Text("CONTENIDO PÚBLICO", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color.White.copy(alpha = 0.6f))
        Spacer(modifier = Modifier.height(8.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            sections.forEachIndexed { index, (label, icon) ->
                val isSelected = selectedPageIndex == index
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (isSelected) Color.White else Color.White.copy(alpha = 0.1f))
                        .clickable { onSectionClick(index) }
                        .padding(vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(icon, contentDescription = null, modifier = Modifier.size(16.dp), tint = if (isSelected) Color(0xFF1B3A6B) else Color.White)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(label, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = if (isSelected) Color(0xFF1B3A6B) else Color.White)
                    }
                }
            }
        }
    }
}

@Composable
fun NavigationBarHorizontal(selectedPageIndex: Int, onSectionClick: (Int) -> Unit) {
    val sections = listOf("Emergencia", "Recursos", "Protocolos", "Contactos")

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 24.dp, end = 24.dp, top = 4.dp, bottom = 4.dp)
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        sections.forEachIndexed { index, section ->
            val isSelected = selectedPageIndex == index
            Column(
                modifier = Modifier.clickable { onSectionClick(index) },
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(if (isSelected) Color.White else Color.Transparent)
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = section,
                        color = if (isSelected) Color(0xFF1B3A6B) else Color.White.copy(alpha = 0.6f),
                        fontSize = 14.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                    )
                }
            }
        }
    }
}

@Composable
fun FixedHeader(onLogout: () -> Unit, userName: String = "Juan P.", roleName: String = "Estudiante") {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .height(64.dp)
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Logo Izquierda
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(32.dp).border(1.dp, Color.White.copy(alpha = 0.5f), CircleShape), contentAlignment = Alignment.Center) {
                    Icon(
                        Icons.Default.Security,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = "PCIA. DE BUENOS AIRES",
                        fontSize = 8.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                    Text(
                        text = "Jefatura Distrital San Miguel",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }

            // Acciones Derecha (User + Logout)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = userName,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(Color(0xFFDCFCE7))
                            .padding(horizontal = 6.dp, vertical = 1.dp)
                    ) {
                        Text(
                            text = "VISTA FINAL",
                            color = Color(0xFF166534),
                            fontSize = 8.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
                Spacer(modifier = Modifier.width(10.dp))
                IconButton(
                    onClick = { onLogout() },
                    modifier = Modifier
                        .size(36.dp)
                        .background(Color.White.copy(alpha = 0.2f), RoundedCornerShape(8.dp))
                ) {
                    Icon(
                        Icons.Default.Logout,
                        contentDescription = "Salir",
                        modifier = Modifier.size(18.dp),
                        tint = Color.White
                    )
                }
            }
        }
    }
}

@Composable
fun BottomNavigationBarPlaceholder() {
    NavigationBar(
        containerColor = Color.White,
        tonalElevation = 8.dp,
        modifier = Modifier.navigationBarsPadding().height(64.dp)
    ) {
        val items = listOf(
            Triple("Inicio", Icons.Default.Home, "Inicio"),
            Triple("Alertas", Icons.Default.Notifications, "Alertas"),
            Triple("Reportar", Icons.Default.Assignment, "Reportar"),
            Triple("Perfil", Icons.Default.Person, "Perfil")
        )

        items.forEach { (label, icon, _) ->
            NavigationBarItem(
                selected = label == "Inicio",
                onClick = { },
                icon = { Icon(icon, contentDescription = label) },
                label = { Text(label, fontSize = 10.sp) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color(0xFF1B3A6B),
                    indicatorColor = Color(0xFFE3F2FD)
                )
            )
        }
    }
}

@Composable
fun AdminSidebar(modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxHeight(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column {
            Box(
                modifier = Modifier.fillMaxWidth().height(4.dp).background(
                    brush = Brush.horizontalGradient(colors = listOf(Color(0xFF1B3A6B), Color(0xFF2563EB)))
                )
            )
            Column(modifier = Modifier.padding(12.dp)) {
                Text("CONTENIDO PÚBLICO", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = Color.LightGray)
                Spacer(modifier = Modifier.height(12.dp))
                
                val menuItems = listOf(
                    Triple(Icons.Default.Home, "Inicio", true),
                    Triple(Icons.Default.Map, "Planos", false),
                    Triple(Icons.Default.Phone, "Contactos", false),
                    Triple(Icons.Default.Assignment, "Protocolos", false),
                    Triple(Icons.Default.Book, "Recursos", false),
                    Triple(Icons.Default.Warning, "Novedades", false),
                    Triple(Icons.Default.CheckCircle, "Solicitudes", false)
                )
                
                menuItems.forEach { (icon, text, active) ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(if (active) Color(0xFF1B3A6B) else Color.Transparent)
                            .padding(8.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Icon(icon, contentDescription = null, modifier = Modifier.size(16.dp), tint = if (active) Color.White else Color(0xFF475569))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text, fontSize = 11.sp, color = if (active) Color.White else Color(0xFF475569), maxLines = 1)
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                Text("ACCIONES", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = Color.LightGray)
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth().padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Visibility, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color(0xFF475569))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Vista previa", fontSize = 11.sp, color = Color(0xFF475569))
                }
            }
        }
    }
}

@Composable
fun AdminMainPanel(modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxHeight(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column {
            Box(
                modifier = Modifier.fillMaxWidth().height(4.dp).background(
                    brush = Brush.horizontalGradient(colors = listOf(Color(0xFF2563EB), Color(0xFF1B3A6B)))
                )
            )
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Panel de Control", fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFF1B3A6B))
                Text("Resumen de contenido", fontSize = 11.sp, color = Color.Gray)
                
                Spacer(modifier = Modifier.height(20.dp))
                
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    SummaryCard(icon = Icons.Default.Map, label = "Planos", value = "Cargado")
                    SummaryCard(icon = Icons.Default.Assignment, label = "Protocolos", value = "12")
                    SummaryCard(icon = Icons.Default.Book, label = "Recursos", value = "8")
                    SummaryCard(icon = Icons.Default.Phone, label = "Contactos", value = "5")
                }
            }
        }
    }
}

@Composable
fun SummaryCard(icon: ImageVector, label: String, value: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFF1F5F9), RoundedCornerShape(12.dp))
            .padding(12.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(icon, contentDescription = null, tint = Color(0xFF1B3A6B), modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.height(4.dp))
            Text(value, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1E293B))
            Text(label, fontSize = 9.sp, color = Color.Gray, textAlign = TextAlign.Center)
        }
    }
}

@Composable
fun EmergencyModule() {
    Card(
        modifier = Modifier
            .padding(horizontal = 24.dp, vertical = 0.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF7ED)),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column {
            // Borde superior degradado (Estilo marca)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .background(
                        brush = Brush.horizontalGradient(
                            colors = listOf(Color(0xFFC2410C), Color(0xFFFED7AA))
                        )
                    )
            )

            Column(modifier = Modifier.padding(24.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.Warning,
                        contentDescription = null,
                        tint = Color(0xFFC2410C),
                        modifier = Modifier.size(28.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "Ante una emergencia",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Black,
                        color = Color(0xFF9A3412)
                    )
                }
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(
                    text = "Información prioritaria. Ante cualquier situación de riesgo, consultá estos recursos inmediatamente.",
                    fontSize = 15.sp,
                    color = Color(0xFF7C2D12)
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Bloque 1: Visor Plano
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                        .background(Color.White, RoundedCornerShape(12.dp))
                        .border(1.dp, Color.LightGray, RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Default.Description, contentDescription = null, tint = Color.LightGray, modifier = Modifier.size(48.dp))
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Plano de Evacuación", color = Color.Gray, fontWeight = FontWeight.Bold)
                    }
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Button(
                    onClick = {},
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFC2410C)),
                    shape = RoundedCornerShape(12.dp),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.FileDownload, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Descargar plano (PDF)", fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Bloque 2: Contactos
                Text(
                    text = "Contactos de Emergencia",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color(0xFF9A3412)
                )
                Spacer(modifier = Modifier.height(16.dp))
                
                val contacts = listOf(
                    Triple(Icons.Default.LocalFireDepartment, "Bomberos", "100"),
                    Triple(Icons.Default.MedicalServices, "Emergencias Médicas", "107"),
                    Triple(Icons.Default.Phone, "Policía", "911"),
                    Triple(Icons.Default.Apartment, "Dirección", "4664-1234")
                )
                
                contacts.forEach { (icon, name, number) ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .background(Color.White, RoundedCornerShape(12.dp))
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .background(Color(0xFFFED7AA).copy(alpha = 0.3f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(icon, contentDescription = null, modifier = Modifier.size(18.dp), tint = Color(0xFFC2410C))
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = name, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        }
                        Text(
                            text = number,
                            color = Color(0xFFC2410C),
                            fontWeight = FontWeight.Black,
                            fontSize = 16.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ProtocolModule() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 24.dp, end = 24.dp, top = 0.dp, bottom = 16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                Icons.Default.Assignment,
                contentDescription = null,
                tint = Color(0xFF1B3A6B),
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = "Protocolos Vigentes",
                fontSize = 20.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF1B3A6B)
            )
        }
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Text(
            text = "Documentación oficial con procedimientos detallados.",
            fontSize = 14.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(24.dp))

        val protocols = listOf(
            Triple(Icons.Default.LocalFireDepartment, "Incendio", "Acciones paso a paso en caso de fuego."),
            Triple(Icons.Default.MedicalServices, "Primeros Auxilios", "Guía rápida de RCP y emergencias."),
            Triple(Icons.Default.Warning, "Evacuación Sismo", "Zonas seguras y puntos de encuentro.")
        )

        protocols.forEach { (icon, title, desc) ->
            ProtocolCard(icon, title, desc)
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun ProtocolCard(icon: ImageVector, title: String, desc: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
                    .background(
                        brush = Brush.horizontalGradient(
                            colors = listOf(Color(0xFF1B3A6B), Color(0xFF2563EB))
                        )
                    )
            )
            
            Column(modifier = Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .background(Color(0xFFF1F5F9), RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(icon, contentDescription = null, tint = Color(0xFF1B3A6B), modifier = Modifier.size(24.dp))
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(text = title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF1B3A6B))
                        Text(text = desc, fontSize = 13.sp, color = Color.Gray)
                    }
                }
                
                Spacer(modifier = Modifier.height(20.dp))
                
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    TextButton(
                        onClick = {},
                        modifier = Modifier.weight(1f).border(1.dp, Color(0xFFE0E0E0), RoundedCornerShape(12.dp)),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Default.Visibility, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color.Gray)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Ver", color = Color.Gray, fontSize = 13.sp)
                    }
                    
                    Button(
                        onClick = {},
                        modifier = Modifier.weight(1.3f).height(40.dp),
                        contentPadding = PaddingValues(),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    brush = Brush.horizontalGradient(
                                        colors = listOf(Color(0xFF1B3A6B), Color(0xFF2563EB))
                                    )
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.FileDownload, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color.White)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Descargar", fontSize = 13.sp, color = Color.White)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ResourcesModule() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 24.dp, end = 24.dp, top = 0.dp, bottom = 16.dp)
    ) {
        Text(
            text = "Recursos Complementarios",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1B3A6B)
        )
        
        Spacer(modifier = Modifier.height(20.dp))

        ResourceItem(Icons.Default.PlayCircle, "Video: RCP Básico", "Técnicas esenciales de reanimación.")
        Spacer(modifier = Modifier.height(12.dp))
        ResourceItem(Icons.Default.Event, "Calendario de Simulacros", "Fechas programadas para el ciclo 2024.")
    }
}

@Composable
fun ResourceItem(icon: ImageVector, title: String, desc: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.8f))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(Color(0xFF1B3A6B), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = title, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color(0xFF1B3A6B))
                Text(text = desc, fontSize = 12.sp, color = Color.DarkGray)
            }
            Icon(Icons.Default.FileDownload, contentDescription = null, tint = Color(0xFF2563EB), modifier = Modifier.size(24.dp))
        }
    }
}

@Composable
fun ContactosModule() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 24.dp, end = 24.dp, top = 0.dp, bottom = 16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                Icons.Default.Phone,
                contentDescription = null,
                tint = Color(0xFF1B3A6B),
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = "Contactos de Emergencia",
                fontSize = 20.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF1B3A6B)
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Líneas de asistencia inmediata disponibles las 24hs.",
            fontSize = 14.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(20.dp))

        val contacts = listOf(
            Triple(Icons.Default.LocalFireDepartment, "Bomberos", "100"),
            Triple(Icons.Default.MedicalServices, "Emergencias Médicas", "107"),
            Triple(Icons.Default.Phone, "Policía", "911"),
            Triple(Icons.Default.Security, "Defensa Civil", "103"),
            Triple(Icons.Default.Apartment, "Dirección Escolar", "4664-1234")
        )

        contacts.forEach { (icon, name, number) ->
            ContactCard(icon, name, number)
            Spacer(modifier = Modifier.height(12.dp))
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Info Institucional al final
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.5f))
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text("Información de la Institución", fontWeight = FontWeight.Bold, color = Color(0xFF1B3A6B))
                Text("Jefatura Distrital San Miguel", fontSize = 13.sp, color = Color.Gray)
                Spacer(modifier = Modifier.height(12.dp))
                val links = listOf("Privacidad", "Mapa del Sitio")
                links.forEach { link ->
                    Text(link, color = Color(0xFF2563EB), fontSize = 12.sp, modifier = Modifier.padding(vertical = 4.dp).clickable { })
                }
            }
        }
    }
}

@Composable
fun ContactCard(icon: ImageVector, name: String, number: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(Color(0xFFF1F5F9), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = Color(0xFF1B3A6B), modifier = Modifier.size(20.dp))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = name, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Color(0xFF1B3A6B))
                Text(text = "Número de emergencia", fontSize = 12.sp, color = Color.Gray)
            }
            Text(
                text = number,
                color = Color(0xFF2563EB),
                fontWeight = FontWeight.Black,
                fontSize = 18.sp,
                modifier = Modifier.clickable { /* Intent dial */ }
            )
        }
    }
}

@Composable
fun Footer() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HorizontalDivider(modifier = Modifier.padding(bottom = 16.dp), color = Color.LightGray.copy(alpha = 0.5f))
        Text(
            text = "© 2024 Jefatura Distrital San Miguel",
            color = Color.Gray,
            fontSize = 12.sp
        )
        Text(
            text = "Desarrollado por J.V.E.S.",
            color = Color(0xFF1B3A6B),
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 4.dp)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Text("Privacidad", fontSize = 11.sp, color = Color(0xFF1B3A6B))
            Text("Contacto", fontSize = 11.sp, color = Color(0xFF1B3A6B))
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
fun AdminDashboardPreview() {
    EscuelaSeguraAPPTheme {
        AdminDashboard(onLogout = {})
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
fun StudentDashboardPreview() {
    EscuelaSeguraAPPTheme {
        StudentDashboard(onLogout = {})
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
fun PersonalDashboardPreview() {
    EscuelaSeguraAPPTheme {
        PersonalDashboard(onLogout = {})
    }
}

@Preview(showBackground = true)
@Composable
fun LoginPreview() {
    EscuelaSeguraAPPTheme {
        LoginScreen(onLoginSuccess = {}, onNavigateToRegister = {})
    }
}

@Preview(showBackground = true)
@Composable
fun RegisterPreview() {
    EscuelaSeguraAPPTheme {
        RegisterScreen(onNavigateToLogin = {})
    }
}
