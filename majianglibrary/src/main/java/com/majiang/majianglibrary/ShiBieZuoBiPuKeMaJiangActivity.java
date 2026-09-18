package com.majiang.majianglibrary;

import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;

import com.majiang.majianglibrary.bean.DrawingView;
import com.majiang.majianglibrary.scale.Layout;
import com.majiang.majianglibrary.weixinpicture.ImagePagerAdapter;
import com.majiang.majianglibrary.weixinpicture.HackyViewPager;

import java.util.ArrayList;

import uk.co.senab.photoview.PhotoViewAttacher;

public class ShiBieZuoBiPuKeMaJiangActivity extends AppCompatActivity {

    private ImageView iv_return;
    private DrawingView drawingView;
    private TextView tv_clear;
    private TextView tv_save;
    private LinearLayout linear_bottom;
    private ScrollView scrollView;
    private boolean isFirstOnResume=true;//第一次进入onResume

    //查看大图，about big image show
    private ImageView iv_big;
    private TextView tv_num;
    private HackyViewPager view_pager_big;
    private ImagePagerAdapter mAdapter;
    public boolean isOpenedImage = false;//大图是否显示
    public boolean isOpeningImage;// 是否正在执行打开浏览大图页面动画
    public boolean isClosingImage;// 是否正在执行关闭浏览大图页面动画
    private ImageView iv_1,iv_2;
    private int imagePositionNow = 0;
    private ImageView ivClicked = null;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.shibiezuobipukemajiaing);
        View root = findViewById(R.id.root);
        ImmerseLayoutUtil.setImmerseLayout(this,root);
        iv_return = findViewById(R.id.iv_return);
        scrollView = findViewById(R.id.scrollView);
        iv_1 = findViewById(R.id.iv_1);
        iv_2 = findViewById(R.id.iv_2);

        drawingView = findViewById(R.id.drawingView);
        tv_clear = findViewById(R.id.tv_clear);
        tv_save = findViewById(R.id.tv_save);
        linear_bottom = findViewById(R.id.linear_bottom);

        iv_big = findViewById(R.id.iv_big);
        tv_num = findViewById(R.id.tv_num);
        view_pager_big = findViewById(R.id.view_pager_big);
        View.OnClickListener listener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (v.getId() == R.id.iv_return) {
                    ShiBieZuoBiPuKeMaJiangActivity.this.finish();
                }
                if(v.getId()==R.id.iv_1){
                    imagePositionNow = 0;
                    view_pager_big.setCurrentItem(imagePositionNow);
                    showPictureToCenter(iv_1);
                }
                if(v.getId()==R.id.iv_2){
                    imagePositionNow = 1;
                    view_pager_big.setCurrentItem(imagePositionNow);
                    showPictureToCenter(iv_2);
                }
                if(v.getId()==R.id.tv_clear){
                    drawingView.clear();
                }
                if(v.getId()==R.id.tv_save){
                    savePath();
                }
            }
        };
        iv_return.setOnClickListener(listener);
        iv_1.setOnClickListener(listener);
        iv_2.setOnClickListener(listener);

        tv_clear.setOnClickListener(listener);
        tv_save.setOnClickListener(listener);

        String sinedString = SharedPrefrenceUtil.getString(ShiBieZuoBiPuKeMaJiangActivity.this,"signature_majiangpuke","");
        if(!sinedString.equals("")){
            drawingView.setPath(PathUtil.stringToPath(sinedString));
            drawingView.setSined(true);
            linear_bottom.setVisibility(View.GONE);
        }
        setViewPagerBigData();
    }
    private void savePath(){
        Path path = drawingView.getPath();
        if(path.isEmpty()){
            Toast.makeText(this,"签名为空,请签名",Toast.LENGTH_SHORT).show();
            return ;
        }
        String pathStringContent = PathUtil.pathToString(drawingView.getOptions());
        SharedPrefrenceUtil.saveString(ShiBieZuoBiPuKeMaJiangActivity.this,"signature_majiangpuke",pathStringContent);
        linear_bottom.setVisibility(View.GONE);
        drawingView.setSined(true);
        Toast.makeText(this,"签名已保存",Toast.LENGTH_SHORT).show();
    }

//    //显示 图片移动到中心位置的动画
//    private void showPictureToCenter() {
//        if (isOpenedImage || isOpeningImage) {//已经打开大图
//            return;
//        } else {
//            isOpeningImage = true;
//        }
//        hidTitle();
//        //获取viewPager在屏幕中的位置
//        Rect startBounds = new Rect();
//        viewPager.getGlobalVisibleRect(startBounds);
//        //获取根布局的宽高
//        Rect maxBounds = new Rect();
//        View root = findViewById(R.id.root);
//        Point globalOffset = new Point();
//        root.getGlobalVisibleRect(maxBounds, globalOffset);
//        TranslateAnimation aa = new TranslateAnimation(0, 0, startBounds.bottom - Layout.getScale(720), (root.getHeight() - viewPager.getHeight()) / 2);
//        aa.setDuration(300);
//        aa.setAnimationListener(new Animation.AnimationListener() {
//            @Override
//            public void onAnimationStart(Animation animation) {
//
//            }
//
//            @Override
//            public void onAnimationEnd(Animation animation) {
//                isOpenedImage = true;
//                isOpeningImage = false;
//                iv_big.setVisibility(View.INVISIBLE);
//                view_pager_big.setVisibility(View.VISIBLE);
//                tv_num.setVisibility(View.VISIBLE);
//            }
//
//            @Override
//            public void onAnimationRepeat(Animation animation) {
//
//            }
//        });
//        iv_big.startAnimation(aa);
//    }

    @Override
    public void onResume(){
        super.onResume();
        Log.e("------------>","onResume");
        if(isFirstOnResume){
            isFirstOnResume = false;
            Log.e("------------>","isFirstOnResum=true");
            scrollView.post(new Runnable() {
                @Override
                public void run() {
                    scrollView.smoothScrollTo(0,1500);

                }
            });

        }
    }
    //显示 图片移动到中心位置的动画
    private void showPictureToCenter(ImageView iv) {
        ivClicked = iv;
        if (isOpenedImage || isOpeningImage) {//已经打开大图
            return;
        } else {
            isOpeningImage = true;
        }
        //获取viewPager在屏幕中的位置
        Rect startBounds = new Rect();
        ivClicked.getGlobalVisibleRect(startBounds);
        //获取根布局的宽高
        Rect maxBounds = new Rect();
        View root = findViewById(R.id.root);
        Point globalOffset = new Point();
        root.getGlobalVisibleRect(maxBounds, globalOffset);
        TranslateAnimation aa = new TranslateAnimation(0, 0, ivClicked.getY(), (root.getHeight() - ivClicked.getHeight()) / 2);
        aa.setDuration(300);
        aa.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {

            }

            @Override
            public void onAnimationEnd(Animation animation) {
                isOpenedImage = true;
                isOpeningImage = false;
                iv_big.setVisibility(View.INVISIBLE);
                view_pager_big.setVisibility(View.VISIBLE);
                tv_num.setVisibility(View.VISIBLE);
            }

            @Override
            public void onAnimationRepeat(Animation animation) {

            }
        });
        iv_big.startAnimation(aa);
    }
    private void setViewPagerBigData() {
        ArrayList<Integer> resIds = new ArrayList<>();
        resIds.add(R.mipmap.shibiepukemajiang_01);
        resIds.add(R.mipmap.shibiepukemajiang_02);
        mAdapter = new ImagePagerAdapter(getSupportFragmentManager(), resIds);
        view_pager_big.setAdapter(mAdapter);
        tv_num.setText((imagePositionNow + 1) + "/" + resIds.size());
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
                imagePositionNow = arg0;
                tv_num.setText((arg0 + 1) + "/" + resIds.size());
                if (isOpenedImage) {
                }
            }
        });
        view_pager_big.setCurrentItem(imagePositionNow);
    }
    //显示 图片从中心位置移动到初始位置的动画
    public void showPictureToStart() {
        //获取viewPager在屏幕中的位置
        Rect startBounds = new Rect();
        ivClicked.getGlobalVisibleRect(startBounds);
        //获取根布局的宽高
        Rect maxBounds = new Rect();
        View root = findViewById(R.id.root);
        Point globalOffset = new Point();
        root.getGlobalVisibleRect(maxBounds, globalOffset);
        TranslateAnimation aa = new TranslateAnimation(0, 0, (root.getHeight() - ivClicked.getHeight()) / 2, ivClicked.getY());
        aa.setDuration(300);
        aa.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {
                view_pager_big.setVisibility(View.INVISIBLE);
            }

            @Override
            public void onAnimationEnd(Animation animation) {
                Log.e("----------->", "end picture to start");
                isOpenedImage = false;
                isClosingImage = false;
                tv_num.setVisibility(View.INVISIBLE);
            }

            @Override
            public void onAnimationRepeat(Animation animation) {

            }
        });
        iv_big.startAnimation(aa);
    }
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == KeyEvent.KEYCODE_BACK
                && event.getRepeatCount() == 0) {
            if (isOpenedImage) {
                if (isClosingImage) {
                    return true;
                } else {
                    isClosingImage = true;
                    PhotoViewAttacher mAttacher = mAdapter.getFragments().get(imagePositionNow).getmAttacher();
                    mAttacher.setScale(mAttacher.getMinimumScale(), 0, 0, true);
                    new Thread() {
                        public void run() {
                            try {
                                Thread.sleep(250);
                                ShiBieZuoBiPuKeMaJiangActivity.this.runOnUiThread(new Runnable() {
                                    @Override
                                    public void run() {
                                        showPictureToStart();
                                    }
                                });
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                    }.start();
                }
            } else {
                finish();
            }
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }
}
