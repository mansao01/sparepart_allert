package com.mansao.sparepartallert.data

import com.mansao.sparepartallert.data.local.RoomDatabase
import com.mansao.sparepartallert.data.local.model.SparepartAllertData
import javax.inject.Inject


interface SparepartAllertRepository {
    suspend fun insertData(data: SparepartAllertData)

    suspend fun getAllData(): List<SparepartAllertData>

    suspend fun getDetailData(id: Int): SparepartAllertData

    suspend fun finishAllert(id: Int, finished: Boolean = true): Int
}


class SparepartAllertRepositoryImpl @Inject constructor(
    private val roomDatabase: RoomDatabase
) : SparepartAllertRepository {
    override suspend fun insertData(data: SparepartAllertData) {
        roomDatabase.dao().insertData(data)
    }

    override suspend fun getAllData(): List<SparepartAllertData> {
        val data = roomDatabase.dao().getAllData()
        return data
    }

    override suspend fun getDetailData(id:Int): SparepartAllertData {
        return roomDatabase.dao().getDetailData(id)
    }

    override suspend fun finishAllert(id: Int, finished: Boolean): Int {
        return roomDatabase.dao().finishAllert(id, finished)
    }


}