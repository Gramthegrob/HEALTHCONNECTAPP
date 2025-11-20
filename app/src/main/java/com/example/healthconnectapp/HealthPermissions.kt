package com.example.healthconnectapp


import androidx.health.connect.client.permission.HealthPermission


object HealthPermissions {
    val permissions = setOf(
        HealthPermission.getReadPermission(androidx.health.connect.client.records.HeartRateRecord::class),
        HealthPermission.getReadPermission(androidx.health.connect.client.records.RespiratoryRateRecord::class),
        HealthPermission.getReadPermission(androidx.health.connect.client.records.SleepSessionRecord::class)
    )
}