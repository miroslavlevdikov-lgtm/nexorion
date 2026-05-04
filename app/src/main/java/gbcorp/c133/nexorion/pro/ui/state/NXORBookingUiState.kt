package gbcorp.c133.nexorion.pro.ui.state

data class NXORBookingUiState(
    val serviceName: String,
    val bookingNumber: String,
    val customerFirstName: String,
    val customerLastName: String,
    val timestamp: String,
)