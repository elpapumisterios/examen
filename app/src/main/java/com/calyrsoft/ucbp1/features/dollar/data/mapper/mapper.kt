package com.calyrsoft.ucbp1.features.dollar.data.mapper

import com.calyrsoft.ucbp1.features.dollar.data.database.entity.DollarEntity
import com.calyrsoft.ucbp1.features.dollar.domain.model.DollarModel

fun DollarEntity.toModel(): DollarModel {
    return DollarModel(
        compraOficial = compraOficial,
        ventaOficial = ventaOficial,
        compraParalelo = compraParalelo,
        ventaParalelo = ventaParalelo,
        fechaActualizacion = fechaActualizacion
    )
}

fun DollarModel.toEntity(): DollarEntity {
    return DollarEntity(
        compraOficial = compraOficial,
        ventaOficial = ventaOficial,
        compraParalelo = compraParalelo,
        ventaParalelo = ventaParalelo,
        fechaActualizacion = fechaActualizacion
    )
}
