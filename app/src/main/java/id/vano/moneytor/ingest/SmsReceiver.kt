package id.vano.moneytor.ingest

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.provider.Telephony
import android.util.Log

/**
 * M0 stub for SMS ingestion.
 * Only logs that an SMS broadcast arrived — never logs SMS content or sender details.
 */
class SmsReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context?, intent: Intent?) {
        if (intent?.action == Telephony.Sms.Intents.SMS_RECEIVED_ACTION) {
            Log.d(TAG, "SMS received")
        }
    }

    private companion object {
        const val TAG = "MoneytorSmsReceiver"
    }
}
