package com.calyrsoft.ucbp1.features.dollar.data.repository

import com.calyrsoft.ucbp1.features.dollar.data.datasource.DollarLocalDataSource
import com.calyrsoft.ucbp1.features.dollar.data.datasource.RealTimeRemoteDataSource
import com.calyrsoft.ucbp1.features.dollar.domain.model.DollarModel
import com.calyrsoft.ucbp1.features.dollar.domain.repository.IDollarRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.onEach

class DollarRepository(
    private val realTimeRemoteDataSource: RealTimeRemoteDataSource,
    private val localDataSource: DollarLocalDataSource
) : IDollarRepository {

    override suspend fun getDollar(): Flow<DollarModel> {
        return realTimeRemoteDataSource.getDollarUpdates()
            .onEach { dollar ->
                // Agregamos la fecha de actualización antes de guardar
                val updatedDollar = dollar.copy(
                    fechaActualizacion = System.currentTimeMillis().toString()
                )
                // Guardamos en Room (histórico)
                localDataSource.insert(updatedDollar)
            }
    }

    // Método adicional si quieres obtener el histórico completo desde Room
    suspend fun getHistoric(): List<DollarModel> {
        return localDataSource.getList()
    }
}
