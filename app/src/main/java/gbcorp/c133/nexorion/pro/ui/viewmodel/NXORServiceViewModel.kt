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

class NXORServiceViewModel(
    private val serviceRepository: NXORServiceRepository
) : ViewModel() {
    private val _servicesState =
        MutableStateFlow<NXORDataUiState<List<ServiceModel>>>(NXORDataUiState.Initial)
    val servicesState: StateFlow<NXORDataUiState<List<ServiceModel>>>
        get() = _servicesState.asStateFlow()

    init {
        observeServices()
    }

    private fun observeServices() {
        viewModelScope.launch {
            serviceRepository.observeAll().collect { services ->
                _servicesState.update {
                    NXORDataUiState.from(services)
                }
            }
        }
    }
}