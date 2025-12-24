package com.batterysup.premium.code.fragment;

import android.support.v4.app.*;
import android.view.*;
import android.os.*;
import com.batterysup.premium.code.*;

public class BatteryInfoFragment extends Fragment {


	View view;
	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container,
							 Bundle savedInstanceState) {
// Inflate the layout for this fragment
		view = inflater.inflate(R.layout.batteryinfofragment, container, false);

		return view;
	}
}