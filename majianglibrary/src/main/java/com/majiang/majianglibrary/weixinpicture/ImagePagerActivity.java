package com.majiang.majianglibrary.weixinpicture;

import java.util.ArrayList;

import android.os.Bundle;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;

import com.majiang.majianglibrary.R;
import com.majiang.majianglibrary.StatusBarUtils;

/**
 * 图片查看器
 */
public class ImagePagerActivity extends FragmentActivity {
	private static final String STATE_POSITION = "STATE_POSITION";
	public static final String EXTRA_IMAGE_INDEX = "image_index";
	public static final String EXTRA_IMAGE_URLS = "resIds";

	private HackyViewPager view_pager_big;
	private int pagerPosition;
	private TextView tv_num;
	private ArrayList<Integer> resIds;
	private int way=1;//way = 1 查看消息图片 ，way  = 2 查看商家版商品详情图片。
	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.see_big_pic);
		StatusBarUtils.with(this).init();
		way = getIntent().getIntExtra("way",1);
		pagerPosition = getIntent().getIntExtra(EXTRA_IMAGE_INDEX, 0);
		resIds = getIntent().getIntegerArrayListExtra(EXTRA_IMAGE_URLS);
		view_pager_big = (HackyViewPager) findViewById(R.id.view_pager_big);
		tv_num = findViewById(R.id.tv_num);
		view_pager_big.setVisibility(View.VISIBLE);
		tv_num.setVisibility(View.VISIBLE);
		ImagePagerAdapter mAdapter = new ImagePagerAdapter(getSupportFragmentManager(), resIds);
		view_pager_big.setAdapter(mAdapter);

		if(way ==1){
			tv_num.setVisibility(View.GONE);
		}else{
			tv_num.setVisibility(View.VISIBLE);
		}
		tv_num.setText((pagerPosition+1)+"/"+resIds.size());
		// 更新下标
		view_pager_big.setOnPageChangeListener(new ViewPager.OnPageChangeListener() {

			@Override
			public void onPageScrollStateChanged(int arg0) {
			}

			@Override
			public void onPageScrolled(int arg0, float arg1, int arg2) {
			}

			@Override
			public void onPageSelected(int arg0) {
				tv_num.setText((arg0+1)+"/"+resIds.size());
			}

		});
		if (savedInstanceState != null) {
			pagerPosition = savedInstanceState.getInt(STATE_POSITION);
		}

		view_pager_big.setCurrentItem(pagerPosition);
	}

	@Override
	public void onSaveInstanceState(Bundle outState) {
		super.onSaveInstanceState(outState);
		outState.putInt(STATE_POSITION, view_pager_big.getCurrentItem());
	}

	private class ImagePagerAdapter extends FragmentStatePagerAdapter {

		public ArrayList<Integer> resIds;

		public ImagePagerAdapter(FragmentManager fm, ArrayList<Integer> resIds) {
			super(fm);
			this.resIds = resIds;
		}

		@Override
		public int getCount() {
			return resIds == null ? 0 : resIds.size();
		}

		@Override
		public Fragment getItem(int position) {
			int resId = resIds.get(position);
			return ImageDetailFragment.newInstance(resId);
		}

	}

	public void finishActivity(){
		finish();
	}
	public boolean onKeyDown(int keyCode, KeyEvent event) {
		if (keyCode == KeyEvent.KEYCODE_BACK
				&& event.getRepeatCount() == 0) {
			finishActivity();
			return true;
		}
		return super.onKeyDown(keyCode, event);
	}
}
