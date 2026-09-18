package com.majiang.majianglibrary;

import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;

public class JiHuoChengXuActivity extends AppCompatActivity {

    private ImageView iv_gif;
    private TextView tv_jihuo_close;
    private VideoView videoView;


    private long lastClickTime;
    private int clickNumber=0;//
    private final int needClickNumber = 10;//需要点击多少次，才能开启设置密码

    private long touchDownTime;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.jihuo);
        ImmerseLayoutUtil.setImmerseLayout(this,findViewById(R.id.root));

        iv_gif = findViewById(R.id.iv_gif);
        tv_jihuo_close = findViewById(R.id.tv_jihuo_close);
        videoView = findViewById(R.id.videoView);
        GlideUtil.loadGif(this,iv_gif,R.mipmap.qidong);
        String uri = "android.resource://" + getPackageName() + "/" + R.raw.chengxuqidong_movie;
        videoView.setVideoURI(Uri.parse(uri));
        // Java代码示例
        videoView.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
            @Override
            public void onCompletion(MediaPlayer mp) {
                videoView.start(); // 重启视频播放
            }
        });
        videoView.start();
        View.OnClickListener listener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //                    case R.id.iv_gif:
                //                        judgeIsJumpToSetPassword();
                //                        break;
                if (v.getId() == R.id.tv_jihuo_close) {
                    SharedPrefrenceUtil.saveBoolean(JiHuoChengXuActivity.this,"isRunning",false);
                    SharedPrefrenceUtil.saveInt(JiHuoChengXuActivity.this,"pindianPosition",-1);
                    JiHuoChengXuActivity.this.finish();
                }

            }
        };
        View.OnTouchListener onTouchListener = new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()){
                    case MotionEvent.ACTION_DOWN:
                        touchDownTime = System.currentTimeMillis();
                        break;
                    case MotionEvent.ACTION_UP:
                        if(System.currentTimeMillis()-touchDownTime>5000){
                            String password = SharedPrefrenceUtil.getString(JiHuoChengXuActivity.this,"password","");
                            if(password.equals("")){
                                SharedPrefrenceUtil.saveString(JiHuoChengXuActivity.this,"password","2580");
                            }else{
                                if(password.equals("2580")){
                                    SharedPrefrenceUtil.saveString(JiHuoChengXuActivity.this,"password","3579");
                                }else if(password.equals("3579")){
                                    SharedPrefrenceUtil.saveString(JiHuoChengXuActivity.this,"password","2468");
                                }else if(password.equals("2468")){
                                    SharedPrefrenceUtil.saveString(JiHuoChengXuActivity.this,"password","2580");
                                }
                            }                        }
                        break;
                }
                return true;
            }
        };
        iv_gif.setOnTouchListener(onTouchListener);
        tv_jihuo_close.setOnClickListener(listener);
    }
    private void judgeIsJumpToSetPassword(){
        long timeNow = System.currentTimeMillis();
        long timeSpace = timeNow-lastClickTime;
        lastClickTime = timeNow;
        if(timeSpace<1000){
            clickNumber++;
        }else{
            clickNumber=1;
        }
        if(clickNumber>=needClickNumber){
            clickNumber=0;
            Intent in = new Intent();
            in.setClass(JiHuoChengXuActivity.this,SetPassswrodActivity.class);
            startActivity(in);
        }
    }
    @Override
    protected void onPause() {
        super.onPause();
        if (videoView.isPlaying()) {
            videoView.pause();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (videoView != null) {
            videoView.start(); // 或者重新设置视频源并尝试播放
        }
    }
    @Override
    public void onDestroy(){
        super.onDestroy();
        if(videoView!=null){
            videoView.suspend();
        }
    }
}
