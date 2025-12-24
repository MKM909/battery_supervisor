package com.batterysup.premium.code.fragment;

import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.os.Build;
import com.batterysup.premium.code.R;
import com.race604.drawable.wave.WaveDrawable;
import android.graphics.drawable.ColorDrawable;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.*;
import android.os.*;

public class FastChargingFragment extends Fragment {


	View view;
	private int progressStatus = 0;
    private Handler handler = new Handler();
	Animation animation;
	Button optimizebtn;
	ImageView tornado;
	TextView indicatortxt;
	WaveDrawable mWaveDrawable;
	
	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container,
							 Bundle savedInstanceState) {
// Inflate the layout for this fragment
		view = inflater.inflate(R.layout.fastchargingfragment, container, false);

		ImageView img = view.findViewById(R.id.imageView);
		mWaveDrawable = new WaveDrawable(getContext(), R.drawable.fastcharging);
		img.setImageDrawable(mWaveDrawable);
		mWaveDrawable.setWaveAmplitude(30);
		mWaveDrawable.setWaveLength(500);
		optimizebtn = view.findViewById(R.id.optimizeBtn);
		tornado = view.findViewById(R.id.tornado);
		indicatortxt = view.findViewById(R.id.indicator);
		
		img.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View view) {
					
					optimizebtn.setText("OPTIMIZED");
					
				}
			});
		
		
		
		
		
		
		progressStatus = 0;


		// Start the lengthy operation in a background thread

		new Thread(new Runnable() {
				@Override
				public void run() {



					while(progressStatus < 10000){


						// Update the progress status
						progressStatus +=5;

						// Try to sleep the thread for 20 milliseconds

						try{
							Thread.sleep(5);


						}catch(InterruptedException e){
							e.printStackTrace();
						}

						// Update the progress bar

						handler.post(new Runnable() {
								@Override
								public void run() {
									mWaveDrawable.setLevel(progressStatus);




								}
							});
					}
				}
			}).start();
			
		return view;
	}
	
	
	public void onAnimationStart(Animation animation) {  

    }  


    public void onAnimationEnd(Animation animation) {  

    }  


    public void onAnimationRepeat(Animation animation) {  

    }  
	
}