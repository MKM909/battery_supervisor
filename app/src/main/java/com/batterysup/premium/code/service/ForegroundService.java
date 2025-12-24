package com.batterysup.premium.code.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.support.annotation.Nullable;
import android.support.v4.app.NotificationCompat;
import com.batterysup.premium.code.activities.*;
import com.batterysup.premium.code.R;
import android.os.*;
import android.widget.*;
import com.batterysup.premium.code.broadcastReceiver.*;
import android.content.*;

public class ForegroundService extends Service {
    public static final String CHANNEL_ID = "ForegroundServiceChannel";
	
	
	int batteryLevel;
	int batteryHealth;
	float batteryPercentage;
	
    @Override
    public void onCreate() {
        super.onCreate();
    }
    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        String input = intent.getStringExtra("inputExtra");
        createNotificationChannel();
        Intent notificationIntent = new Intent(this, MainActivity.class);
        PendingIntent pendingIntent = PendingIntent.getActivity(this,
																0, notificationIntent, 0);
        Notification notification = new NotificationCompat.Builder(this, CHANNEL_ID)
			.setContentTitle("Battery Supervisor")
			.setContentText(input)
			.setSmallIcon(android.R.drawable.ic_lock_idle_low_battery)
			.setContentIntent(pendingIntent)
			.build();
        startForeground(1, notification);
        //do heavy work on a background thread
		
		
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
		
		AlarmReceiverTest mBatteryLevelReceiver = new AlarmReceiverTest();
		registerReceiver(mBatteryLevelReceiver, new IntentFilter(
							 Intent.ACTION_BATTERY_CHANGED));
		

		switch(batteryLevel){

			case 15:

				Intent dialog2 = new Intent(this,OutsideDialogActivity.class);
				this.startActivity(dialog2);
				break;

			case 30:

				Intent dialog3 = new Intent(this,OutsideDialogActivity.class);
				this.startActivity(dialog3);
				break;


			case 60:

				NotificationManager NotificationManager = (NotificationManager) this.getSystemService( this.NOTIFICATION_SERVICE ) ;
				NotificationCompat.Builder Builder = new NotificationCompat.Builder(this, CHANNEL_ID ) ;
				Builder.setContentTitle( "Battery Supervisor" ) ;
				Builder.setStyle(new NotificationCompat.BigTextStyle()
								 .bigText("Your Battery percent is "+batteryPercentage+"% , "+"Battety health is "+ batteryHealth+" , Battery level is "+batteryLevel));
				Builder.setTicker( "Battery Supervisor" ) ;
				Builder.setContentText( "Your Battery percent is "+batteryPercentage+"% , "+"Battety health is "+ batteryHealth+" , Battery level is "+batteryLevel ) ;
				Builder.setPriority(NotificationCompat.PRIORITY_HIGH);
				Builder.setCategory(NotificationCompat.CATEGORY_REMINDER);
				Builder.setSmallIcon(android.R.drawable.ic_lock_idle_low_battery) ;
				Builder.setAutoCancel( false ) ;
				if (android.os.Build.VERSION. SDK_INT >= android.os.Build.VERSION_CODES. O ) {
					int importance = NotificationManager. IMPORTANCE_HIGH ;
					NotificationChannel notificationChannel = new NotificationChannel(CHANNEL_ID , "NOTIFICATION_CHANNEL_NAME" , importance) ;
					Builder.setChannelId( CHANNEL_ID ) ;
					assert NotificationManager != null;
					NotificationManager.createNotificationChannel(notificationChannel) ;
				}
				PendingIntent Intent = PendingIntent.getActivity(this, 0,												new Intent(this, MainActivity.class), PendingIntent.FLAG_UPDATE_CURRENT);
				Builder.setContentIntent(Intent);
				assert NotificationManager != null;
				NotificationManager.notify(( int ) System. currentTimeMillis () , Builder.build()) ;



				break;

			case 40:

				NotificationManager NotificationManager2 = (NotificationManager) this.getSystemService( this.NOTIFICATION_SERVICE ) ;
				NotificationCompat.Builder Builder2 = new NotificationCompat.Builder(this, CHANNEL_ID ) ;
				Builder2.setContentTitle( "Battery Supervisor" ) ;
				Builder2.setStyle(new NotificationCompat.BigTextStyle()
								  .bigText("Your Battery percent is "+batteryPercentage+"% , "+"Battety health is "+ batteryHealth+" , Battery level is "+batteryLevel));
				Builder2.setTicker( "Battery Supervisor" ) ;
				Builder2.setContentText( "Your Battery percent is "+batteryPercentage+"% , "+"Battety health is "+ batteryHealth+" , Battery level is "+batteryLevel ) ;
				Builder2.setPriority(NotificationCompat.PRIORITY_HIGH);
				Builder2.setCategory(NotificationCompat.CATEGORY_REMINDER);
				Builder2.setSmallIcon(android.R.drawable.ic_lock_idle_low_battery) ;
				Builder2.setAutoCancel( false ) ;
				if (android.os.Build.VERSION. SDK_INT >= android.os.Build.VERSION_CODES. O ) {
					int importance = NotificationManager2. IMPORTANCE_HIGH ;
					NotificationChannel notificationChannel = new NotificationChannel(CHANNEL_ID , "NOTIFICATION_CHANNEL_NAME" , importance) ;
					Builder2.setChannelId( CHANNEL_ID ) ;
					assert NotificationManager2 != null;
					NotificationManager2.createNotificationChannel(notificationChannel) ;
				}
				PendingIntent Intent2 = PendingIntent.getActivity(this, 0,												new Intent(this, MainActivity.class), PendingIntent.FLAG_UPDATE_CURRENT);
				Builder2.setContentIntent(Intent2);
				assert NotificationManager2 != null;
				NotificationManager2.notify(( int ) System. currentTimeMillis () , Builder2.build()) ;



				break;

			case 20:


				Intent dialog4 = new Intent(this,OutsideDialogActivity.class);
				this.startActivity(dialog4);

				NotificationManager NotificationManager3 = (NotificationManager) this.getSystemService( this.NOTIFICATION_SERVICE ) ;
				NotificationCompat.Builder Builder3 = new NotificationCompat.Builder(this, CHANNEL_ID ) ;
				Builder3.setContentTitle( "Battery Supervisor" ) ;
				Builder3.setStyle(new NotificationCompat.BigTextStyle()
								  .bigText("Your Battery percent is "+batteryPercentage+"% , "+"Battety health is "+ batteryHealth+" , Battery level is "+batteryLevel));
				Builder3.setTicker( "Battery Supervisor" ) ;
				Builder3.setContentText( "Your Battery percent is "+batteryPercentage+"% , "+"Battety health is "+ batteryHealth+" , Battery level is "+batteryLevel ) ;
				Builder3.setPriority(NotificationCompat.PRIORITY_HIGH);
				Builder3.setCategory(NotificationCompat.CATEGORY_REMINDER);
				Builder3.setSmallIcon(android.R.drawable.ic_lock_idle_low_battery) ;
				Builder3.setAutoCancel( false ) ;
				if (android.os.Build.VERSION. SDK_INT >= android.os.Build.VERSION_CODES. O ) {
					int importance = NotificationManager3. IMPORTANCE_HIGH ;
					NotificationChannel notificationChannel = new NotificationChannel(CHANNEL_ID , "NOTIFICATION_CHANNEL_NAME" , importance) ;
					Builder3.setChannelId( CHANNEL_ID ) ;
					assert NotificationManager3 != null;
					NotificationManager3.createNotificationChannel(notificationChannel) ;
				}
				PendingIntent Intent3 = PendingIntent.getActivity(this, 0,												new Intent(this, MainActivity.class), PendingIntent.FLAG_UPDATE_CURRENT);
				Builder3.setContentIntent(Intent3);
				assert NotificationManager3 != null;
				NotificationManager3.notify(( int ) System. currentTimeMillis () , Builder3.build()) ;



				break;

			case 10:

				Intent dialog1 = new Intent(this,OutsideDialogActivity.class);
				this.startActivity(dialog1);


				NotificationManager NotificationManager4 = (NotificationManager) this.getSystemService( this.NOTIFICATION_SERVICE ) ;
				NotificationCompat.Builder Builder4 = new NotificationCompat.Builder(this, CHANNEL_ID ) ;
				Builder4.setContentTitle( "Battery Supervisor" ) ;
				Builder4.setStyle(new NotificationCompat.BigTextStyle()
								  .bigText("Your Battery percent is "+batteryPercentage+"% , "+"Battety health is "+ batteryHealth+" , Battery level is "+batteryLevel + " . Micah it is low just leave it alone , please "));
				Builder4.setTicker( "Battery Low" ) ;
				Builder4.setContentText( "Your Battery percent is "+batteryPercentage+"% , "+"Battety health is "+ batteryHealth+" , Battery level is "+batteryLevel + " . Micah it is low just leave it alone , please ") ;
				Builder4.setPriority(NotificationCompat.PRIORITY_HIGH);
				Builder4.setCategory(NotificationCompat.CATEGORY_REMINDER);
				Builder4.setSmallIcon(android.R.drawable.ic_lock_idle_low_battery) ;
				Builder4.setAutoCancel( false ) ;
				if (android.os.Build.VERSION. SDK_INT >= android.os.Build.VERSION_CODES. O ) {
					int importance = NotificationManager4. IMPORTANCE_HIGH ;
					NotificationChannel notificationChannel = new NotificationChannel(CHANNEL_ID , "NOTIFICATION_CHANNEL_NAME" , importance) ;
					Builder4.setChannelId( CHANNEL_ID ) ;
					assert NotificationManager4 != null;
					NotificationManager4.createNotificationChannel(notificationChannel) ;
				}
				PendingIntent Intent4 = PendingIntent.getActivity(this, 0,												new Intent(this, MainActivity.class), PendingIntent.FLAG_UPDATE_CURRENT);
				Builder4.setContentIntent(Intent4);
				assert NotificationManager4 != null;
				NotificationManager4.notify(( int ) System. currentTimeMillis () , Builder4.build()) ;



				break;

			case 1:

				NotificationManager NotificationManager5 = (NotificationManager) this.getSystemService( this.NOTIFICATION_SERVICE ) ;
				NotificationCompat.Builder Builder5 = new NotificationCompat.Builder(this, CHANNEL_ID ) ;
				Builder5.setContentTitle( "Battery Supervisor" ) ;
				Builder5.setStyle(new NotificationCompat.BigTextStyle()
								  .bigText("Your Battery percent is "+batteryPercentage+"% , "+"Battety health is "+ batteryHealth+" , Battery level is "+batteryLevel + " . Micah it is low just leave it alone , please "));
				Builder5.setTicker( "Battery Extremely Low" ) ;
				Builder5.setContentText( "Your Battery percent is "+batteryPercentage+"% , "+"Battety health is "+ batteryHealth+" , Battery level is "+batteryLevel + " . Micah it is dead just leave it alone , please " ) ;
				Builder5.setPriority(NotificationCompat.PRIORITY_HIGH);
				Builder5.setCategory(NotificationCompat.CATEGORY_REMINDER);
				Builder5.setSmallIcon(android.R.drawable.ic_lock_idle_low_battery) ;
				Builder5.setAutoCancel( false ) ;
				if (android.os.Build.VERSION. SDK_INT >= android.os.Build.VERSION_CODES. O ) {
					int importance = NotificationManager5. IMPORTANCE_HIGH ;
					NotificationChannel notificationChannel = new NotificationChannel(CHANNEL_ID , "NOTIFICATION_CHANNEL_NAME" , importance) ;
					Builder5.setChannelId( CHANNEL_ID ) ;
					assert NotificationManager5 != null;
					NotificationManager5.createNotificationChannel(notificationChannel) ;
				}
				PendingIntent Intent5 = PendingIntent.getActivity(this, 0,												new Intent(this, MainActivity.class), PendingIntent.FLAG_UPDATE_CURRENT);
				Builder5.setContentIntent(Intent5);
				assert NotificationManager5 != null;
				NotificationManager5.notify(( int ) System. currentTimeMillis () , Builder5.build()) ;



				break;
				
		}
		
        //stopSelf();
        return START_NOT_STICKY;
    }
    @Override
    public void onDestroy() {
        super.onDestroy();
    }
    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel serviceChannel = new NotificationChannel(
				CHANNEL_ID,
				"Foreground Service Channel",
				NotificationManager.IMPORTANCE_DEFAULT
            );
            NotificationManager manager = getSystemService(NotificationManager.class);
            manager.createNotificationChannel(serviceChannel);
        }
    }
}
