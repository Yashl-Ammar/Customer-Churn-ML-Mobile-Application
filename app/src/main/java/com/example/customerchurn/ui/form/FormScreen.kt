package com.example.customerchurn.ui.form

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.customerchurn.navigation.Routes

data class FieldError(
    val message: String? = null
)

data class FormErrors(
    val gender: FieldError = FieldError(),
    val seniorCitizen: FieldError = FieldError(),
    val partner: FieldError = FieldError(),
    val dependents: FieldError = FieldError(),
    val tenure: FieldError = FieldError(),
    val phoneService: FieldError = FieldError(),
    val multipleLines: FieldError = FieldError(),
    val internetService: FieldError = FieldError(),
    val onlineSecurity: FieldError = FieldError(),
    val onlineBackup: FieldError = FieldError(),
    val deviceProtection: FieldError = FieldError(),
    val techSupport: FieldError = FieldError(),
    val streamingTV: FieldError = FieldError(),
    val streamingMovies: FieldError = FieldError(),
    val contract: FieldError = FieldError(),
    val paperlessBilling: FieldError = FieldError(),
    val paymentMethod: FieldError = FieldError(),
    val monthlyCharges: FieldError = FieldError(),
    val totalCharges: FieldError = FieldError()
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormScreen(navController: NavController, viewModel: FormViewModel = hiltViewModel()) {

    val state by viewModel.state.collectAsState()
    val scrollState = rememberScrollState()

    var gender by remember { mutableStateOf("") }
    var seniorCitizen by remember { mutableStateOf("") }
    var partner by remember { mutableStateOf("") }
    var dependents by remember { mutableStateOf("") }
    var tenure by remember { mutableStateOf("") }
    var phoneService by remember { mutableStateOf("") }
    var multipleLines by remember { mutableStateOf("") }
    var internetService by remember { mutableStateOf("") }
    var onlineSecurity by remember { mutableStateOf("") }
    var onlineBackup by remember { mutableStateOf("") }
    var deviceProtection by remember { mutableStateOf("") }
    var techSupport by remember { mutableStateOf("") }
    var streamingTV by remember { mutableStateOf("") }
    var streamingMovies by remember { mutableStateOf("") }
    var contract by remember { mutableStateOf("") }
    var paperlessBilling by remember { mutableStateOf("") }
    var paymentMethod by remember { mutableStateOf("") }
    var monthlyCharges by remember { mutableStateOf("") }
    var totalCharges by remember { mutableStateOf("") }

    var errors by remember { mutableStateOf(FormErrors()) }
    var showValidationErrors by remember { mutableStateOf(false) }

    fun validateForm(): Boolean {
        val newErrors = FormErrors(
            gender = FieldError(if (gender.isBlank()) "Gender is required" else null),
            seniorCitizen = FieldError(if (seniorCitizen.isBlank()) "Senior Citizen status is required" else null),
            partner = FieldError(if (partner.isBlank()) "Partner status is required" else null),
            dependents = FieldError(if (dependents.isBlank()) "Dependents status is required" else null),
            tenure = FieldError(
                when {
                    tenure.isBlank() -> "Tenure is required"
                    tenure.toIntOrNull() == null -> "Must be a number"
                    tenure.toInt() < 0 -> "Must be 0 or greater"
                    tenure.toInt() > 100 -> "Must be 100 or less"
                    else -> null
                }
            ),
            phoneService = FieldError(if (phoneService.isBlank()) "Phone Service status is required" else null),
            multipleLines = FieldError(if (multipleLines.isBlank()) "Multiple Lines status is required" else null),
            internetService = FieldError(if (internetService.isBlank()) "Internet Service is required" else null),
            onlineSecurity = FieldError(if (onlineSecurity.isBlank()) "Online Security status is required" else null),
            onlineBackup = FieldError(if (onlineBackup.isBlank()) "Online Backup status is required" else null),
            deviceProtection = FieldError(if (deviceProtection.isBlank()) "Device Protection status is required" else null),
            techSupport = FieldError(if (techSupport.isBlank()) "Tech Support status is required" else null),
            streamingTV = FieldError(if (streamingTV.isBlank()) "Streaming TV status is required" else null),
            streamingMovies = FieldError(if (streamingMovies.isBlank()) "Streaming Movies status is required" else null),
            contract = FieldError(if (contract.isBlank()) "Contract type is required" else null),
            paperlessBilling = FieldError(if (paperlessBilling.isBlank()) "Paperless Billing status is required" else null),
            paymentMethod = FieldError(if (paymentMethod.isBlank()) "Payment Method is required" else null),
            monthlyCharges = FieldError(
                when {
                    monthlyCharges.isBlank() -> "Monthly Charges is required"
                    monthlyCharges.toDoubleOrNull() == null -> "Must be a valid number"
                    monthlyCharges.toDouble() <= 0 -> "Must be greater than 0"
                    monthlyCharges.toDouble() > 10000 -> "Value seems too high"
                    else -> null
                }
            ),
            totalCharges = FieldError(
                when {
                    totalCharges.isBlank() -> "Total Charges is required"
                    totalCharges.toDoubleOrNull() == null -> "Must be a valid number"
                    totalCharges.toDouble() < 0 -> "Must be 0 or greater"
                    else -> null
                }
            )
        )

        errors = newErrors
        return listOf(
            newErrors.gender, newErrors.seniorCitizen, newErrors.partner, newErrors.dependents,
            newErrors.tenure, newErrors.phoneService, newErrors.multipleLines, newErrors.internetService,
            newErrors.onlineSecurity, newErrors.onlineBackup, newErrors.deviceProtection, newErrors.techSupport,
            newErrors.streamingTV, newErrors.streamingMovies, newErrors.contract, newErrors.paperlessBilling,
            newErrors.paymentMethod, newErrors.monthlyCharges, newErrors.totalCharges
        ).all { it.message == null }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Customer Churn Prediction",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        bottomBar = {
            Surface(
                shadowElevation = 8.dp,
                tonalElevation = 3.dp
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    if (state.isLoading) {
                        LinearProgressIndicator(
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                    }

                    Button(
                        onClick = {
                            showValidationErrors = true
                            if (validateForm()) {
                                // Map Senior Citizen value
                                val seniorCitizenValue = when (seniorCitizen) {
                                    "Yes" -> "1"
                                    "No" -> "0"
                                    else -> seniorCitizen
                                }

                                viewModel.handleIntent(
                                    FormIntent.Submit(
                                        mapOf(
                                            "gender" to gender,
                                            "SeniorCitizen" to seniorCitizenValue,
                                            "Partner" to partner,
                                            "Dependents" to dependents,
                                            "tenure" to tenure,
                                            "PhoneService" to phoneService,
                                            "MultipleLines" to multipleLines,
                                            "InternetService" to internetService,
                                            "OnlineSecurity" to onlineSecurity,
                                            "OnlineBackup" to onlineBackup,
                                            "DeviceProtection" to deviceProtection,
                                            "TechSupport" to techSupport,
                                            "StreamingTV" to streamingTV,
                                            "StreamingMovies" to streamingMovies,
                                            "Contract" to contract,
                                            "PaperlessBilling" to paperlessBilling,
                                            "PaymentMethod" to paymentMethod,
                                            "MonthlyCharges" to monthlyCharges,
                                            "TotalCharges" to totalCharges
                                        )
                                    )
                                )
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        enabled = !state.isLoading
                    ) {
                        Icon(
                            imageVector = Icons.Default.Send,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (state.isLoading) "Processing..." else "Submit Prediction",
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(scrollState)
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            // Personal Information Section
            SectionHeader(title = "Personal Information", icon = Icons.Default.Person)
            DropdownField(
                value = gender,
                onValueChange = {
                    gender = it
                    if (showValidationErrors) validateForm()
                },
                label = "Gender",
                options = listOf("Male", "Female"),
                error = if (showValidationErrors) errors.gender.message else null
            )
            DropdownField(
                value = seniorCitizen,
                onValueChange = {
                    seniorCitizen = it
                    if (showValidationErrors) validateForm()
                },
                label = "Senior Citizen",
                options = listOf("Yes", "No"),
                error = if (showValidationErrors) errors.seniorCitizen.message else null
            )
            DropdownField(
                value = partner,
                onValueChange = {
                    partner = it
                    if (showValidationErrors) validateForm()
                },
                label = "Partner",
                options = listOf("Yes", "No"),
                error = if (showValidationErrors) errors.partner.message else null
            )
            DropdownField(
                value = dependents,
                onValueChange = {
                    dependents = it
                    if (showValidationErrors) validateForm()
                },
                label = "Dependents",
                options = listOf("Yes", "No"),
                error = if (showValidationErrors) errors.dependents.message else null
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Account Information Section
            SectionHeader(title = "Account Information", icon = Icons.Default.AccountCircle)
            ValidatedTextField(
                value = tenure,
                onValueChange = {
                    tenure = it
                    if (showValidationErrors) validateForm()
                },
                label = "Tenure (months)",
                placeholder = "e.g., 12",
                keyboardType = KeyboardType.Number,
                error = if (showValidationErrors) errors.tenure.message else null
            )
            ValidatedTextField(
                value = monthlyCharges,
                onValueChange = {
                    monthlyCharges = it
                    if (showValidationErrors) validateForm()
                },
                label = "Monthly Charges",
                placeholder = "e.g., 50.25",
                keyboardType = KeyboardType.Decimal,
                error = if (showValidationErrors) errors.monthlyCharges.message else null
            )
            ValidatedTextField(
                value = totalCharges,
                onValueChange = {
                    totalCharges = it
                    if (showValidationErrors) validateForm()
                },
                label = "Total Charges",
                placeholder = "e.g., 603.00",
                keyboardType = KeyboardType.Decimal,
                error = if (showValidationErrors) errors.totalCharges.message else null
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Services Section
            SectionHeader(title = "Phone Services", icon = Icons.Default.Phone)
            DropdownField(
                value = phoneService,
                onValueChange = {
                    phoneService = it
                    if (showValidationErrors) validateForm()
                },
                label = "Phone Service",
                options = listOf("Yes", "No"),
                error = if (showValidationErrors) errors.phoneService.message else null
            )
            DropdownField(
                value = multipleLines,
                onValueChange = {
                    multipleLines = it
                    if (showValidationErrors) validateForm()
                },
                label = "Multiple Lines",
                options = listOf("Yes", "No", "No phone service"),
                error = if (showValidationErrors) errors.multipleLines.message else null
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Internet Services Section
            SectionHeader(title = "Internet Services", icon = Icons.Default.Star)
            DropdownField(
                value = internetService,
                onValueChange = {
                    internetService = it
                    if (showValidationErrors) validateForm()
                },
                label = "Internet Service",
                options = listOf("DSL", "Fiber optic", "No"),
                error = if (showValidationErrors) errors.internetService.message else null
            )
            DropdownField(
                value = onlineSecurity,
                onValueChange = {
                    onlineSecurity = it
                    if (showValidationErrors) validateForm()
                },
                label = "Online Security",
                options = listOf("Yes", "No", "No internet service"),
                error = if (showValidationErrors) errors.onlineSecurity.message else null
            )
            DropdownField(
                value = onlineBackup,
                onValueChange = {
                    onlineBackup = it
                    if (showValidationErrors) validateForm()
                },
                label = "Online Backup",
                options = listOf("Yes", "No", "No internet service"),
                error = if (showValidationErrors) errors.onlineBackup.message else null
            )
            DropdownField(
                value = deviceProtection,
                onValueChange = {
                    deviceProtection = it
                    if (showValidationErrors) validateForm()
                },
                label = "Device Protection",
                options = listOf("Yes", "No", "No internet service"),
                error = if (showValidationErrors) errors.deviceProtection.message else null
            )
            DropdownField(
                value = techSupport,
                onValueChange = {
                    techSupport = it
                    if (showValidationErrors) validateForm()
                },
                label = "Tech Support",
                options = listOf("Yes", "No", "No internet service"),
                error = if (showValidationErrors) errors.techSupport.message else null
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Streaming Services Section
            SectionHeader(title = "Streaming Services", icon = Icons.Default.PlayArrow)
            DropdownField(
                value = streamingTV,
                onValueChange = {
                    streamingTV = it
                    if (showValidationErrors) validateForm()
                },
                label = "Streaming TV",
                options = listOf("Yes", "No", "No internet service"),
                error = if (showValidationErrors) errors.streamingTV.message else null
            )
            DropdownField(
                value = streamingMovies,
                onValueChange = {
                    streamingMovies = it
                    if (showValidationErrors) validateForm()
                },
                label = "Streaming Movies",
                options = listOf("Yes", "No", "No internet service"),
                error = if (showValidationErrors) errors.streamingMovies.message else null
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Billing Information Section
            SectionHeader(title = "Billing Information", icon = Icons.Default.ShoppingCart)
            DropdownField(
                value = contract,
                onValueChange = {
                    contract = it
                    if (showValidationErrors) validateForm()
                },
                label = "Contract",
                options = listOf("Month-to-month", "One year", "Two year"),
                error = if (showValidationErrors) errors.contract.message else null
            )
            DropdownField(
                value = paperlessBilling,
                onValueChange = {
                    paperlessBilling = it
                    if (showValidationErrors) validateForm()
                },
                label = "Paperless Billing",
                options = listOf("Yes", "No"),
                error = if (showValidationErrors) errors.paperlessBilling.message else null
            )
            DropdownField(
                value = paymentMethod,
                onValueChange = {
                    paymentMethod = it
                    if (showValidationErrors) validateForm()
                },
                label = "Payment Method",
                options = listOf("Electronic check", "Mailed check", "Bank transfer (automatic)", "Credit card (automatic)"),
                error = if (showValidationErrors) errors.paymentMethod.message else null
            )

            // API Error Message
            state.error?.let {
                Spacer(modifier = Modifier.height(16.dp))
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Warning,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onErrorContainer
                        )
                        Text(
                            text = it,
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }

            // Validation Error Summary
            if (showValidationErrors && errors.let { e ->
                    listOf(e.gender, e.seniorCitizen, e.partner, e.dependents, e.tenure,
                        e.phoneService, e.multipleLines, e.internetService, e.onlineSecurity,
                        e.onlineBackup, e.deviceProtection, e.techSupport, e.streamingTV,
                        e.streamingMovies, e.contract, e.paperlessBilling, e.paymentMethod,
                        e.monthlyCharges, e.totalCharges).any { it.message != null }
                }) {
                Spacer(modifier = Modifier.height(16.dp))
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.8f)
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onErrorContainer
                        )
                        Text(
                            text = "Please fix all validation errors before submitting",
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }

            // Extra padding at bottom
            Spacer(modifier = Modifier.height(24.dp))
        }
    }

    // Navigate on success
    LaunchedEffect(state.success) {
        if (state.success) {
            navController.navigate(Routes.RESULT) {
                popUpTo(Routes.FORM) { inclusive = true }
            }
        }
    }
}

@Composable
fun SectionHeader(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(24.dp)
        )
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
    }
    HorizontalDivider(
        thickness = 1.dp,
        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
    )
    Spacer(modifier = Modifier.height(12.dp))
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DropdownField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    options: List<String>,
    modifier: Modifier = Modifier,
    error: String? = null
) {
    var expanded by remember { mutableStateOf(false) }

    Column(modifier = modifier.fillMaxWidth()) {
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = it },
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = value,
                onValueChange = {},
                readOnly = true,
                label = { Text(label) },
                trailingIcon = {
                    Row {
                        if (error != null) {
                            Icon(
                                imageVector = Icons.Default.Warning,
                                contentDescription = "Error",
                                tint = MaterialTheme.colorScheme.error,
                                modifier = Modifier.padding(end = 4.dp)
                            )
                        }
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor()
                    .padding(vertical = 4.dp),
                shape = MaterialTheme.shapes.medium,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = if (error != null) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = if (error != null) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.outline.copy(alpha = 0.5f),
                ),
                isError = error != null
            )
            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                options.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option) },
                        onClick = {
                            onValueChange(option)
                            expanded = false
                        }
                    )
                }
            }
        }
        if (error != null) {
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(start = 16.dp, top = 4.dp)
            )
        }
    }
}

@Composable
fun ValidatedTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    modifier: Modifier = Modifier,
    keyboardType: KeyboardType = KeyboardType.Text,
    error: String? = null
) {
    Column(modifier = modifier.fillMaxWidth()) {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            label = { Text(label) },
            placeholder = { Text(placeholder, style = MaterialTheme.typography.bodySmall) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            shape = MaterialTheme.shapes.medium,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = if (error != null) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = if (error != null) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.outline.copy(alpha = 0.5f),
                errorBorderColor = MaterialTheme.colorScheme.error
            ),
            isError = error != null,
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            trailingIcon = {
                if (error != null) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = "Error",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        )
        if (error != null) {
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(start = 16.dp, top = 4.dp)
            )
        }
    }
}