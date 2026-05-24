package com.mansao.sparepartallert.data.local.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "sparepart_data")
data class SparepartAllertData(
    @PrimaryKey(autoGenerate = true)
    val id: Int? = null,
    @ColumnInfo(name = "so_number")
    val soNumber: String,
    @ColumnInfo(name = "date")
    val date: String,
    @ColumnInfo(name = "bank")
    val bank: String,
    @ColumnInfo(name = "machine_type")
    val machineType: String,
    @ColumnInfo(name = "machine_id")
    val machineId: String,
    @ColumnInfo(name = "note")
    val note: String,
    val imageFilePath:String? ,
    @ColumnInfo(name = "is_finished")
    var isFinished: Boolean = false,

)
