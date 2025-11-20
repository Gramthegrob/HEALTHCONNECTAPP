package com.example.healthconnectapp


import androidx.health.connect.client.HealthConnectClient
import androidx.health.connect.client.records.HeartRateRecord
import androidx.health.connect.client.records.RespiratoryRateRecord
import androidx.health.connect.client.records.SleepSessionRecord
import androidx.health.connect.client.request.ReadRecordsRequest
import androidx.health.connect.client.time.TimeRangeFilter
import java.time.Instant


class HealthConnectManager(private val client: HealthConnectClient) {


    suspend fun readHeartRateLast24h(): List<HeartRateRecord> {
        val req = ReadRecordsRequest(
            recordType = HeartRateRecord::class,
            timeRangeFilter = TimeRangeFilter.after(Instant.now().minusSeconds(24 * 3600))
        )
        return client.readRecords(req).records
    }


    suspend fun readRespiratoryRateLast24h(): List<RespiratoryRateRecord> {
        val req = ReadRecordsRequest(
            recordType = RespiratoryRateRecord::class,
            timeRangeFilter = TimeRangeFilter.after(Instant.now().minusSeconds(24 * 3600))
        )
        return client.readRecords(req).records
    }


    suspend fun readSleepLast7d(): List<SleepSessionRecord> {
        val req = ReadRecordsRequest(
            recordType = SleepSessionRecord::class,
            timeRangeFilter = TimeRangeFilter.after(Instant.now().minusSeconds(7 * 24 * 3600))
        )
        return client.readRecords(req).records
    }


    fun calculateSleepHours(record: SleepSessionRecord?): Double? {
        record ?: return null
        val start = record.startTime.toEpochSecond(java.time.ZoneOffset.UTC)
        val end = record.endTime.toEpochSecond(java.time.ZoneOffset.UTC)
        return (end - start) / 3600.0
    }
}