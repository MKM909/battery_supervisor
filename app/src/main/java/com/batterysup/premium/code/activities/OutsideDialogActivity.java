package com.batterysup.premium.code.activities;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import com.batterysup.premium.code.R;
import android.app.*;
import android.content.*;
import android.provider.*;
import android.net.*;

public class OutsideDialogActivity extends AppCompatActivity {
	
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.oda);
		AlertDialog.Builder builder = new AlertDialog.Builder(OutsideDialogActivity.this);

		// Set the message show for the Alert time
		builder.setMessage("Your Battery is low please Recharge, If you ignore Micah it will damage your phone so stop please. Oh and if you think you made me so you can remove me , well you can't , Hahahahah. ");

		// Set Alert Title
		builder.setTitle("Alert !");

		// Set Cancelable false for when the user clicks on the outside the Dialog Box then it will remain show
		builder.setCancelable(false);

		// Set the positive button with yes name Lambda OnClickListener method is use of DialogInterface interface.
		builder.setPositiveButton("Go To App settings", new DialogInterface.OnClickListener() {
				@Override
				public void onClick(DialogInterface dialog, int which){

					Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
					intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
					Uri uri = Uri.fromParts("package", OutsideDialogActivity.this.getPackageName(), null);
					intent.setData(uri);
					startActivity(intent);


				}
			});
		builder.setNegativeButton("Dismiss", new DialogInterface.OnClickListener() {
				@Override
				public void onClick(DialogInterface dialog, int which){



				}
			});


		// Create the Alert dialog
		AlertDialog alertDialog = builder.create();
		// Show the Alert Dialog box
		alertDialog.show();
		
		
		
    }


	
	
	
}
