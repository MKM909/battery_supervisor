package com.batterysup.premium.code.activities;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import com.batterysup.premium.code.R;
import eu.long1.spacetablayout.*;
import android.support.v4.app.*;
import java.util.*;
import android.support.v4.view.*;
import com.batterysup.premium.code.fragment.*;

public class MainActivity extends AppCompatActivity {
	SpaceTabLayout tabLayout;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

		List<Fragment> fragmentList = new ArrayList<>();
		fragmentList.add(new SupervisingFragment());
		fragmentList.add(new FastChargingFragment());
		fragmentList.add(new BatteryInfoFragment());

		ViewPager viewPager = (ViewPager) findViewById(R.id.viewPager);
		tabLayout = (SpaceTabLayout) findViewById(R.id.spaceTabLayout);

		//we need the savedInstanceState to get the position
		tabLayout.initialize(viewPager, getSupportFragmentManager(), 
							 fragmentList, savedInstanceState);


	}



	@Override
	protected void onSaveInstanceState(Bundle outState) {
		tabLayout.saveState(outState);
		super.onSaveInstanceState(outState);
	}


}