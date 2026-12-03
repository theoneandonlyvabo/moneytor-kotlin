package id.vano.moneytor.ingest

import android.content.Context
import android.util.Log
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import id.vano.moneytor.data.MoneytorDatabase

/**
 * M0 setup proof verifying Hilt + WorkManager + Room DI wiring.
 * Does nothing except log execution.
 */
@HiltWorker
class StubSyncWorker @AssistedInject constructor(
    @Assisted appContext: Context,
    @Assisted workerParams: WorkerParameters,
    @Suppress("unused") private val database: MoneytorDatabase,
) : CoroutineWorker(appContext, workerParams) {

    override suspend fun doWork(): Result {
        Log.d(TAG, "StubSyncWorker executed")
        return Result.success()
    }

    private companion object {
        const val TAG = "StubSyncWorker"
    }
}
