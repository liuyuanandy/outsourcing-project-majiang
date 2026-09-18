package com.majiang.majianglibrary.weixinpicture;


import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;

import java.util.ArrayList;
import java.util.HashMap;

public class ImagePagerAdapter extends FragmentStatePagerAdapter {

    private ArrayList<Integer> resIds;
    private HashMap<Integer,ImageDetailFragment> fragments = new HashMap<>();

    public ImagePagerAdapter(FragmentManager fm, ArrayList<Integer> resIds) {
        super(fm);
        this.resIds = resIds;
    }

    @Override
    public int getCount() {
        return resIds == null ? 0 : resIds.size();
    }

    public HashMap<Integer, ImageDetailFragment> getFragments() {
        return fragments;
    }

    @Override
    public Fragment getItem(int position) {
        ImageDetailFragment fragment = ImageDetailFragment.newInstance(resIds.get(position));
        fragments.put(position,fragment);
        return fragment;
    }
}

