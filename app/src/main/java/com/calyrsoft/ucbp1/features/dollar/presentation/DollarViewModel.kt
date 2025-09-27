package com.calyrsoft.ucbp1.features.dollar.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.calyrsoft.ucbp1.features.dollar.domain.model.DollarModel
import com.calyrsoft.ucbp1.features.dollar.domain.usecase.FetchDollarUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class DollarViewModel(
    val fetchDollarUseCase: FetchDollarUseCase
) : ViewModel() {

    sealed class DollarUIState {
        object Loading : DollarUIState()
        class Error(val message: String) : DollarUIState()
        class Success(val data: DollarModel) : DollarUIState()
    }

    private val _uiState = MutableStateFlow<DollarUIState>(DollarUIState.Loading)
    val uiState: StateFlow<DollarUIState> = _uiState.asStateFlow()

    init {
        getDollar()
    }

    fun getDollar() {
        viewModelScope.launch(Dispatchers.IO) {
            fetchDollarUseCase.invoke().collect { data ->
                // Agregamos la fecha de actualización
                val fechaActualizacion = SimpleDateFormat(
                    "dd/MM/yyyy HH:mm:ss", Locale.getDefault()
                ).format(Date())

                val updatedData = data.copy(fechaActualizacion = fechaActualizacion)

                _uiState.value = DollarUIState.Success(updatedData)
            }
        }
    }
}
