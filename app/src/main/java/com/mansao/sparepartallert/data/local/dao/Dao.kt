package com.mansao.sparepartallert.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.mansao.sparepartallert.data.local.model.SparepartAllertData


@Dao
interface SparepartDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertData(data: SparepartAllertData)

    @Query("SELECT * FROM sparepart_data")
    suspend fun getAllData(): List<SparepartAllertData>

    @Query("SELECT * FROM sparepart_data  WHERE id= :id")
    suspend fun getDetailData(id: Int): SparepartAllertData

    @Query("UPDATE sparepart_data SET is_finished = :finished WHERE id= :id")
    suspend fun finishAllert(id: Int, finished: Boolean = true): Int
}