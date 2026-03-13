package com.a0iupbtort2tt3o2.timeblocks.adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.a0iupbtort2tt3o2.timeblocks.fragments.InsightsFragment;
import com.a0iupbtort2tt3o2.timeblocks.fragments.ScheduleFragment;
import com.a0iupbtort2tt3o2.timeblocks.fragments.SettingsFragment;
import com.a0iupbtort2tt3o2.timeblocks.fragments.TodayFragment;

public class ViewPagerAdapter extends FragmentStateAdapter {
    public ViewPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0: return new TodayFragment();
            case 1: return new ScheduleFragment();
            case 2: return new InsightsFragment();
            case 3: return new SettingsFragment();
            default: return new TodayFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 4;
    }
}
