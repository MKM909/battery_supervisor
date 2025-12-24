package com.batterysup.premium.code.activities;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import com.batterysup.premium.code.R;
import android.content.*;
import android.os.*;
import android.widget.*;

public class SplashScreenActivity extends AppCompatActivity {
	private int progressStatus = 0;
    private Handler handler = new Handler();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.splash_screen);
		final TextView tv = (TextView)findViewById(R.id.tv);
        final ProgressBar pb = (ProgressBar)findViewById(R.id.progressbar);
		
		Thread splash=new Thread() {
            public void run() {

                try{
					
					
					progressStatus = 0;


					// Start the lengthy operation in a background thread

					new Thread(new Runnable() {
							@Override
							public void run() {
								while(progressStatus < 100){


									// Update the progress status
									progressStatus +=1;

									// Try to sleep the thread for 20 milliseconds

									try{
										Thread.sleep(100);
									}catch(InterruptedException e){
										e.printStackTrace();
									}

									// Update the progress bar

									handler.post(new Runnable() {
											@Override
											public void run() {
												pb.setProgress(progressStatus);

												// Show the progress on TextView

												tv.setText("Loading .. " + progressStatus+"%");
											}
										});
								}
							}
						}).start();

// set sleep time
                    sleep(10*1000);
                    Intent i =new Intent (getBaseContext(),MainActivity.class);
                    startActivity(i);
                    finish();
                }catch (Exception e){

                }
            }

        };
        splash.start();
		
    }
	
}
