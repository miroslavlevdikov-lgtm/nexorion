package gbcorp.c133.nexorion.pro.ui.composable.shared

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import gbcorp.c133.nexorion.pro.ui.state.NXORDataUiState

@Composable
fun <T> NXORContentWrapper(
    modifier: Modifier = Modifier,
    dataState: NXORDataUiState<T>,
    dataPopulated: @Composable (() -> Unit),
    dataEmpty: @Composable (() -> Unit),
    dataInitial: @Composable (() -> Unit) = {},
) {
    Box(modifier = modifier) {
        when (dataState) {
            is NXORDataUiState.Populated -> {
                dataPopulated()
            }

            NXORDataUiState.Empty -> {
                dataEmpty()
            }

            NXORDataUiState.Initial -> {
                dataInitial()
            }
        }
    }
}