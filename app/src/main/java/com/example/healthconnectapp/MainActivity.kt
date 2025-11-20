package com.example.healthconnectapp


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.lifecycleScope
import com.example.healthconnectapp.ui.theme.HealthConnectAppTheme
import kotlinx.coroutines.launch
import androidx.health.connect.client.HealthConnectClient
import androidx.health.connect.client.permission.HealthPermission
import androidx.health.connect.client.permission.HealthPermissionsRequest
import androidx.health.connect.client.permission.HealthPermissionsRequestContract


class MainActivity : ComponentActivity() {


    private val healthConnectClient by lazy { HealthConnectClient.getOrCreate(this) }


    private val requiredPermissions = setOf(
        HealthPermission.getReadPermission(
            androidx.health.connect.client.records.HeartRateRecord::class
        ),
        HealthPermission.getReadPermission(
            androidx.health.connect.client.records.RespiratoryRateRecord::class
        ),
        HealthPermission.getReadPermission(
            androidx.health.connect.client.records.SleepSessionRecord::class
        )
    )


    private val permissionsLauncher = registerForActivityResult(
        HealthPermissionsRequestContract()
    ) { granted ->
// 'granted' is true if all requested permissions are granted.
// We'll trigger the UI state update via recomposition by updating a mutable state.
        permissionsGrantedState = granted
    }


    // Compose-friendly state backed by activity. Use var so the launcher callback can update it.
    private var permissionsGrantedState by mutableStateOf(false)


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


// Launch permissions request on first start if not already granted
        lifecycleScope.launch {
            val granted = healthConnectClient.permissionController.getGrantedPermissions(requiredPermissions)
            if (!granted.containsAll(requiredPermissions)) {
                permissionsLauncher.launch(HealthPermissionsRequest(requiredPermissions))
            } else {
                permissionsGrantedState = true
            }
        }


        setContent {
            HealthConnectAppTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    MainScreen(
                        permissionsGranted = permissionsGrantedState,
                        onRequestPermissions = { permissionsLauncher.launch(HealthPermissionsRequest(requiredPermissions)) },
                        healthConnectClient = healthConnectClient
                    )
                }
            }
        }
    }
}