package id.vano.moneytor.ingest

import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import android.util.Log

/**
 * M0 stub for notification ingestion.
 * Only logs the source package name — never logs notification text or content.
 */
class MoneytorNotificationListener : NotificationListenerService() {

    override fun onNotificationPosted(sbn: StatusBarNotification?) {
        val packageName = sbn?.packageName ?: return
        Log.d(TAG, "Notification posted from package=$packageName")
    }

    private companion object {
        const val TAG = "MoneytorNotifListener"
    }
}
