package gbcorp.c133.nexorion.pro.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import gbcorp.c133.nexorion.pro.data.repository.NXORBookingRepository
import gbcorp.c133.nexorion.pro.data.repository.NXORServiceRepository
import gbcorp.c133.nexorion.pro.ui.state.NXORBookingUiState
import gbcorp.c133.nexorion.pro.ui.state.NXORDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.format.DateTimeFormatter

class NXORBookingViewModel(
    private val bookingRepository: NXORBookingRepository,
    private val serviceRepository: NXORServiceRepository,
) : ViewModel() {
    private val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss")

    private val _bookingsState =
        MutableStateFlow<NXORDataUiState<List<NXORBookingUiState>>>(NXORDataUiState.Initial)
    val bookingsState: StateFlow<NXORDataUiState<List<NXORBookingUiState>>>
        get() = _bookingsState.asStateFlow()

    init {
        observeBookings()
    }

    private fun observeBookings() {
        viewModelScope.launch {
            bookingRepository.observeAll().collect { bookings ->
                val mapped = bookings.mapNotNull { booking ->
                    serviceRepository.getById(booking.serviceId)?.let { service ->
                        NXORBookingUiState(
                            serviceName = service.name,
                            bookingNumber = booking.bookingNumber,
                            customerFirstName = booking.customerFirstName,
                            customerLastName = booking.customerLastName,
                            timestamp = booking.timestamp.format(formatter)
                        )
                    }
                }

                _bookingsState.update {
                    NXORDataUiState.from(mapped)
                }
            }
        }
    }

    fun cancelBooking(bookingNumber: String){
        viewModelScope.launch {
            bookingRepository.deleteByBookingNumber(bookingNumber)
        }
    }
}