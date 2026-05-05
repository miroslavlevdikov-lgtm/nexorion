package gbcorp.c133.nexorion.pro.data.model

import java.time.LocalTime

data class ServiceModel(
    val id: Int,
    val name: String,
    val description: String,
    val category: String = "",
    val price: Double,
    val availableTime: List<LocalTime>? = null,
    val imageUrl: String,
)
