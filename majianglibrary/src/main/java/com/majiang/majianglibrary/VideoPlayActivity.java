package com.majiang.majianglibrary;

import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.VideoView;

import java.lang.reflect.Field;

import androidx.appcompat.app.AppCompatActivity;

public class VideoPlayActivity extends AppCompatActivity {
    private ImageView iv_return;
    private VideoView videoView;
    private TextView tv_title;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.video_play);
        View root = findViewById(R.id.root);
        ImmerseLayoutUtil.setImmerseLayout(this,root);
        iv_return = findViewById(R.id.iv_return);
        videoView = findViewById(R.id.videoView);
        tv_title = findViewById(R.id.tv_title);
        int type = getIntent().getIntExtra("type",1);
        String uri=null;
        switch (type){
            case 1:
                tv_title.setText("检测透视扑克");
                uri = "android.resource://" + getPackageName() + "/" + R.raw.toushipuke;
                break;
            case 2:
                tv_title.setText("检测透视麻将");
                uri = "android.resource://" + getPackageName() + "/" + R.raw.toushimajiang;
                break;
            case 3:
                tv_title.setText("检测1对1扑克");
                uri = "android.resource://" + getPackageName() + "/" + R.raw.yiduiyipuke;
                break;
            case 4:
                tv_title.setText("检测1对1麻将");
                uri = "android.resource://" + getPackageName() + "/" + R.raw.yiduiyimajiang;
                break;
            case 5:
                tv_title.setText("检测程序麻将");
                uri = "android.resource://" + getPackageName() + "/" + R.raw.chengxumajiang;

                break;
            case 6:
                tv_title.setText("揭秘老千视频");
                uri = "android.resource://" + getPackageName() + "/" + R.raw.jiemilaoqianshipin;
                break;
            default:
                tv_title.setText("检测透视扑克");
                uri = "android.resource://" + getPackageName() + "/" + R.raw.toushipuke;
                break;
        }
//        try {
//            // 获取VideoView对象
//            VideoView videoView = findViewById(R.id.videoView);
//            // 获取MediaPlayer对象
//            MediaPlayer mediaPlayer = videoView.getMediaPlayer();
//            // 设置MediaPlayer的AudioManager为null
//            mediaPlayer.setAudioStreamType(AudioManager.STREAM_MUTE);
//            if (mediaPlayer != null) {
//                mediaPlayer.setVolume(0f, 0f); // 设置左右声道音量均为0
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
        videoView.setVideoURI(Uri.parse(uri));
        videoView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
            @Override
            public void onPrepared(MediaPlayer mediaPlayer) {
                mediaPlayer.setVolume(0,0);
            }
        });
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
                if (v.getId() == R.id.iv_return) {
                    VideoPlayActivity.this.finish();
                }

            }
        };
        iv_return.setOnClickListener(listener);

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
    }}
