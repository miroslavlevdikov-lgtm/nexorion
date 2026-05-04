package gbcorp.c133.nexorion.pro.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import gbcorp.c133.nexorion.pro.data.model.ServiceModel
import gbcorp.c133.nexorion.pro.data.repository.NXORServiceRepository
import gbcorp.c133.nexorion.pro.ui.state.NXORDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class NXORServiceDetailsViewModel(
    private val serviceRepository: NXORServiceRepository,
) : ViewModel() {
    private val _serviceState = MutableStateFlow<NXORDataUiState<ServiceModel>>(NXORDataUiState.Initial)
    val serviceState: StateFlow<NXORDataUiState<ServiceModel>>
        get() = _serviceState.asStateFlow()

    fun observeServiceById(id: Int){
        viewModelScope.launch {
            serviceRepository.observeById(id).collect { service ->
                _serviceState.update {
                    NXORDataUiState.from(service)
                }
            }
        }
    }
}