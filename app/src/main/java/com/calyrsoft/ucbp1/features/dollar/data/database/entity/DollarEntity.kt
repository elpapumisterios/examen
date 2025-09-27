package com.calyrsoft.ucbp1.features.dollar.data.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "dollars")
data class DollarEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    var id: Int = 0,

    @ColumnInfo(name = "compra_oficial")
    var compraOficial: String? = null,

    @ColumnInfo(name = "venta_oficial")
    var ventaOficial: String? = null,

    @ColumnInfo(name = "compra_paralelo")
    var compraParalelo: String? = null,

    @ColumnInfo(name = "venta_paralelo")
    var ventaParalelo: String? = null,

    @ColumnInfo(name = "fecha_actualizacion")
    var fechaActualizacion: String? = null
)
