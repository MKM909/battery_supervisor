package com.batterysup.premium.code.fragment;

import android.support.v4.app.*;
import android.view.*;
import android.os.*;
import com.batterysup.premium.code.*;
import android.content.*;
import android.widget.*;
import android.support.v4.content.*;
import com.batterysup.premium.code.service.*;

public class SupervisingFragment extends Fragment {
	
	View view;
	int view2 = R.layout.activity_main;
	TextView text;
	Intent intent;
	Button btnStartService, btnStopService;
	
	
	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container,
							 Bundle savedInstanceState) {
// Inflate the layout for this fragment
		view = inflater.inflate(R.layout.supervisingfragment, container, false);

		getActivity().registerReceiver(mBatInfoReceiver, new IntentFilter(Intent.ACTION_BATTERY_CHANGED));

		text = view.findViewById(R.id.details);
		btnStartService = view.findViewById(R.id.startBtn);
		btnStopService = view.findViewById(R.id.stopBtn);
		btnStartService.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View v) {
					text.setText("Supervising Started");
					startService();
				}
			});
		btnStopService.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View v) {
					text.setText("Supervising Stoped");
					stopService();
				}
			});
		
		return view;
	}
	
	
	private BroadcastReceiver mBatInfoReceiver = new BroadcastReceiver(){
		@Override


		public void onReceive(Context c, Intent i) {
			int level = i.getIntExtra("level", 0);


			ProgressBar pb = (ProgressBar) view.findViewById(R.id.progressbar);
			TextView percentTxt = (TextView) view.findViewById(R.id.percent);


			pb.setProgress(level);
			percentTxt.setText(level + "%");

			if(level <= 50)
			{

				pb.setProgressDrawable(getContext().getResources().getDrawable(R.drawable.custom_hprogressbar2));

			}
			else if(level <= 20)
			{

				pb.setProgressDrawable(getContext().getResources().getDrawable(R.drawable.custom_hprogressbar3));

			}
			else{

				pb.setProgressDrawable(getContext().getResources().getDrawable(R.drawable.custom_hprogressbar));

			}


			TextView tv = (TextView) view.findViewById(R.id.tv);


			tv.setText("Battery Level: "+Integer.toString(level)+"%");


		}


	};
	
	public void startService() {
        Intent serviceIntent = new Intent(getContext(), ForegroundService.class);
        serviceIntent.putExtra("inputExtra", "Battery supervisor enabled , disable or enable");
        ContextCompat.startForegroundService(getContext(), serviceIntent);
    }
    public void stopService() {
        Intent serviceIntent = new Intent(getContext(), ForegroundService.class);
        getContext().stopService(serviceIntent);
    }

	
	
	
}
