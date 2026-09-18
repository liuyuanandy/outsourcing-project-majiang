package com.majiang.majianglibrary.weixinpicture;

import uk.co.senab.photoview.PhotoViewAttacher;
import uk.co.senab.photoview.PhotoViewAttacher.OnPhotoTapListener;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.bumptech.glide.Glide;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.Target;
import com.majiang.majianglibrary.R;
import com.majiang.majianglibrary.ShiBieZuoBiPuKeMaJiangActivity;
import com.majiang.majianglibrary.scale.Layout;

/**
 * 单张图片显示Fragment
 */
public class ImageDetailFragment extends Fragment {
	private int resId;
	private ImageView mImageView;
	private PhotoViewAttacher mAttacher;

	public static ImageDetailFragment newInstance(int resId) {
		final ImageDetailFragment f = new ImageDetailFragment();

		final Bundle args = new Bundle();
		args.putInt("resId", resId);
		f.setArguments(args);

		return f;
	}

	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		resId = getArguments() != null ? getArguments().getInt("resId") : null;
	}

	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
		final View v = inflater.inflate(R.layout.image_detail_fragment, container, false);
		mImageView = (ImageView) v.findViewById(R.id.image);
		mAttacher = new PhotoViewAttacher(mImageView);
		mAttacher.setOnPhotoTapListener(new OnPhotoTapListener() {

			@Override
			public void onPhotoTap(View arg0, float arg1, float arg2) {
				if(getActivity() instanceof ShiBieZuoBiPuKeMaJiangActivity){
					if(((ShiBieZuoBiPuKeMaJiangActivity)getActivity()).isClosingImage||((ShiBieZuoBiPuKeMaJiangActivity)getActivity()).isOpenedImage==false){
						return;
					}else{
						Log.e("----------->","start closing");
						((ShiBieZuoBiPuKeMaJiangActivity)getActivity()).isClosingImage = true;
						mAttacher.setScale(mAttacher.getMinimumScale(), 0, 0, true);
						new Thread(){
							public void run(){
								try {
									Thread.sleep(250);
									if(getActivity()!=null){
										getActivity().runOnUiThread(new Runnable() {
											@Override
											public void run() {
												Log.e("----------->","start picture to start");
												((ShiBieZuoBiPuKeMaJiangActivity)getActivity()).showPictureToStart();
											}
										});
									}
								} catch (InterruptedException e) {
								}
							}
						}.start();

					}
				}
				if(getActivity() instanceof  ImagePagerActivity){
					((ImagePagerActivity)getActivity()).finishActivity();
				}
			}
		});
		mImageView.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				if(getActivity() instanceof ShiBieZuoBiPuKeMaJiangActivity){
					if(((ShiBieZuoBiPuKeMaJiangActivity)getActivity()).isClosingImage||((ShiBieZuoBiPuKeMaJiangActivity)getActivity()).isOpenedImage==false){
						return;
					}else{
						Log.e("----------->","start closing");
						((ShiBieZuoBiPuKeMaJiangActivity)getActivity()).isClosingImage = true;
						mAttacher.setScale(mAttacher.getMinimumScale(), 0, 0, true);
						new Thread(){
							public void run(){
								try {
									Thread.sleep(250);
									if(getActivity()!=null){
										getActivity().runOnUiThread(new Runnable() {
											@Override
											public void run() {
												Log.e("----------->","start picture to start");
												((ShiBieZuoBiPuKeMaJiangActivity)getActivity()).showPictureToStart();
											}
										});
									}
								} catch (InterruptedException e) {
								}
							}
						}.start();

					}
				}
				if(getActivity() instanceof  ImagePagerActivity){
					((ImagePagerActivity)getActivity()).finishActivity();
				}
			}
		});
		return v;
	}

	@Override
	public void onActivityCreated(Bundle savedInstanceState) {
		super.onActivityCreated(savedInstanceState);
		mImageView.setImageDrawable(getActivity().getResources().getDrawable(resId));
		mAttacher.update();
	}

	public PhotoViewAttacher getmAttacher() {
		return mAttacher;
	}
}
