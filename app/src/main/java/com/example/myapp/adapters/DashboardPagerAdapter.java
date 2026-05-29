package com.example.myapp.adapters;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.myapp.fragments.configuracionFragment;
import com.example.myapp.fragments.inicioFragment;
import com.example.myapp.fragments.promocionesFragment;
import com.example.myapp.fragments.registrarseFragment;


public class DashboardPagerAdapter extends FragmentStateAdapter {

    public DashboardPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0: return new inicioFragment();
            case 1: return new promocionesFragment();
            case 2: return new registrarseFragment();
            case 3: return new configuracionFragment();
            default: return new inicioFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 4;
    }
}