package com.example.theloffle.features.configuración.presentation.ui


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.theloffle.core.UI_System.components.Header
import com.example.theloffle.core.UI_System.theme.AppColors
import com.example.theloffle.features.configuración.presentation.model.SettingsViewModel
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import theloffle.shared.generated.resources.*


// Conecta el formulario con el SettingsViewModel
@Composable
fun ChangePasswordScreenRoot(
    viewModel: SettingsViewModel,
    backClick: () -> Unit
) {
    // Cuando cambia el estado, la pantalla muestra el progreso o el resultado
    val uiState by viewModel.changePasswordUiState.collectAsState()

    ChangePasswordScreen(
        backClick = backClick,
        onChangePassword = viewModel::changePassword,
        isLoading = uiState.isLoading,
        isSuccess = uiState.isSuccess
    )
}


@Composable
fun ChangePasswordScreen(
    backClick: () -> Unit,
    onChangePassword: (currentPassword: String, newPassword: String) -> Unit,
    isLoading: Boolean,
    isSuccess: Boolean?
) {
    var currentPassword by remember { mutableStateOf("") }
    var newPassword by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    val passwordsMismatch = confirmPassword.isNotEmpty() && newPassword != confirmPassword
    val canSubmit = currentPassword.isNotBlank() &&
            newPassword.isNotBlank() &&
            newPassword == confirmPassword

    // Vaciamos los tres campos cuando el cambio se completa correctamente
    LaunchedEffect(isSuccess) {
        if (isSuccess == true) {
            currentPassword = ""
            newPassword = ""
            confirmPassword = ""
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.background)
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(Modifier.height(40.dp))

        Text(
            text = stringResource(Res.string.settings_change_password),
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = AppColors.textPrimary
        )

        Spacer(Modifier.height(24.dp))

        // Reutilizamos este campo para las tres contraseñas y ocultamos los caracteres en pantalla
        when {
            isLoading -> {
                CircularProgressIndicator(color = AppColors.textPrimary)
            }

            // Si el cambio se ha guardado, mostramos la confirmación
            isSuccess == true -> {
                Image(
                    painter = painterResource(Res.drawable.circle_confirmation),
                    contentDescription = null,
                    modifier = Modifier.size(100.dp)
                )

                Spacer(Modifier.height(12.dp))

                Text(
                    text = stringResource(Res.string.change_password_success),
                    color = AppColors.textPrimary
                )
            }

            // Mostramos el formulario al entrar y también si hay que reintentar el cambio
            else -> {
                PasswordField(
                    value = currentPassword,
                    onValueChange = { currentPassword = it },
                    label = Res.string.change_password_current
                )

                Spacer(Modifier.height(12.dp))

                PasswordField(
                    value = newPassword,
                    onValueChange = { newPassword = it },
                    label = Res.string.change_password_new
                )

                Spacer(Modifier.height(12.dp))

                PasswordField(
                    value = confirmPassword,
                    onValueChange = { confirmPassword = it },
                    label = Res.string.change_password_confirm,
                    isError = passwordsMismatch
                )
                // Este aviso aparece al escribir, antes de enviar el formulario
                if (passwordsMismatch) {
                    Text(
                        text = stringResource(Res.string.change_password_mismatch),
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.fillMaxWidth().padding(top = 4.dp)
                    )
                }

                // Este error aparece cuando el ViewModel comunica que el cambio ha fallado
                if (isSuccess == false) {
                    Text(
                        text = stringResource(Res.string.change_password_failed),
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.fillMaxWidth().padding(top = 12.dp)
                    )
                }

                Spacer(Modifier.height(24.dp))

                // Enviamos la contraseña actual y la nueva. La confirmación solo se usa en el formulario
                Button(
                    onClick = { onChangePassword(currentPassword, newPassword) },
                    enabled = canSubmit,
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    shape = RoundedCornerShape(25.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AppColors.buttonPrimary,
                        contentColor = AppColors.textPrimary
                    )
                ) {
                    Text(stringResource(Res.string.settings_change_password))
                }
            }
        }

        if (!isLoading) {
            Spacer(Modifier.height(8.dp))

            TextButton(onClick = backClick) {
                Text(
                    text = stringResource(Res.string.settings_back),
                    color = AppColors.textPrimary
                )
            }
        }
    }
}
// Reutilizamos este campo para las tres contraseñas y ocultamos los caracteres en pantalla
@Composable
private fun PasswordField(
    value: String,
    onValueChange: (String) -> Unit,
    label: StringResource,
    isError: Boolean = false
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(stringResource(label)) },
        singleLine = true,
        isError = isError,
        visualTransformation = PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = AppColors.textPrimary,
            unfocusedTextColor = AppColors.textPrimary,
            focusedLabelColor = AppColors.buttonSecondary,
            unfocusedLabelColor = AppColors.textPrimary,
            focusedBorderColor = AppColors.buttonSecondary,
            unfocusedBorderColor = AppColors.buttonPrimary,
            focusedContainerColor = AppColors.background,
            unfocusedContainerColor = AppColors.background
        ),
        modifier = Modifier.fillMaxWidth()
    )
}