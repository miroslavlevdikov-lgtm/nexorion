package gbcorp.c133.nexorion.pro.data.repository

import gbcorp.c133.nexorion.pro.data.datastore.NXOROnboardingPrefs
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class NXOROnboardingRepo(
    private val nxorOnboardingStoreManager: NXOROnboardingPrefs,
    private val coroutineDispatcher: CoroutineDispatcher,
) {

    fun observeOnboardingState(): Flow<Boolean?> {
        return nxorOnboardingStoreManager.onboardedStateFlow
    }

    suspend fun setOnboardingState(state: Boolean) {
        withContext(coroutineDispatcher) {
            nxorOnboardingStoreManager.setOnboardedState(state)
        }
    }
}