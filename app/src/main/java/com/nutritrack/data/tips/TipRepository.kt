package com.nutritrack.data.tips

import android.content.Context
import com.nutritrack.data.NutriTrackDatabase

class TipRepository(context: Context) {
    private val tipDao = NutriTrackDatabase.getDatabase(context).tipDao()

    suspend fun insert(tip: Tip) {
        tipDao.insert(tip)
    }

    suspend fun delete(tip: Tip) {
        tipDao.delete(tip)
    }

    suspend fun update(tip: Tip) {
        tipDao.update(tip)
    }

    fun getPatientTips(id: Int) = tipDao.getAllPatientTips(id)
}