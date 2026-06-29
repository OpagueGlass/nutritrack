package com.nutritrack.data.tips

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import com.nutritrack.data.patients.Patient


@Entity(
    tableName = "tips",
    foreignKeys = [
        ForeignKey(
            entity = Patient::class,
            parentColumns = ["id"],
            childColumns = ["patientID"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Tip(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val patientID: Int,
    val content: String,
)