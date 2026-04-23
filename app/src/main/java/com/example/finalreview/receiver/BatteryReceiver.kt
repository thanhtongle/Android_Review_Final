import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import android.widget.Toast

class BatteryReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context?, intent: Intent) {
        if (context == null || intent == null) return
        if (intent.action == Intent.ACTION_BATTERY_LOW) {
            Log.d("BatteryReceiver", "battery low broadcast received")
            //toast to tell the user were pausing sync
            //could also emit a snackbar from here by updating some shared state
            Toast.makeText(
                context,
                "Sync paused due to low battery",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}