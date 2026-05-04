package gbcorp.c133.nexorion.pro.ui.state

sealed class NXORDataUiState<out T> {

    object Initial : NXORDataUiState<Nothing>()
    object Empty : NXORDataUiState<Nothing>()

    data class Populated<T : Any>(val data: T) : NXORDataUiState<T>()

    companion object {
        fun <T> from(list: List<T>) = if (list.isEmpty()) Empty else Populated(list)

        fun <T : Any> from(data: T?): NXORDataUiState<T> = if (data == null) Empty else Populated(data)
    }
}