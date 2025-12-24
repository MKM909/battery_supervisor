package com.batterysup.premium.code.broadcastReceiver;
import android.content.*;
import android.os.*;
import android.widget.*;
import android.app.*;
import com.batterysup.premium.code.activities.*;
import android.app.AlertDialog;
import com.batterysup.premium.code.*;
import android.provider.*;
import android.net.*;
import android.view.*;
import android.support.v4.app.*;

public class AlarmReceiverTest extends BroadcastReceiver {
	
	int batteryLevel;
	int batteryHealth;
	float batteryPercentage;
	@Override
	public void onReceive(final Context context, Intent intent) {
		batteryLevel = intent.getIntExtra(
			BatteryManager.EXTRA_LEVEL, 0);
		int maxLevel = intent
			.getIntExtra(BatteryManager.EXTRA_SCALE, 0);
		batteryHealth = intent.getIntExtra(
			BatteryManager.EXTRA_HEALTH,
			BatteryManager.BATTERY_HEALTH_UNKNOWN);
		batteryPercentage = ((float) batteryLevel / (float) maxLevel) * 100;

		// Do something with batteryPercentage and batteryHealth.
		
		// batteryPercentage here ranges 0-100
		
		Toast.makeText(context,"Battery is " + batteryPercentage +"%" + " , health is " + batteryHealth + " , level is "+ batteryLevel,Toast.LENGTH_LONG).show();
	}
	
}
