package com.my.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.majiang.majianglibrary.ImmerseLayoutUtil;
import com.majiang.majianglibrary.SharedPrefrenceUtil;
import com.my.dingjiankeji.R;

public class DingjianKejiActivity extends AppCompatActivity {

    private TextView tv_keji;
    private TextView tv_caifu;
    private long touchDownTime;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.start_app);
        ImmerseLayoutUtil.setImmerseLayout(this,findViewById(R.id.root));
        tv_keji = findViewById(R.id.tv_keji);
        tv_caifu = findViewById(R.id.tv_caifu);

        View.OnTouchListener onTouchListener = new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()){
                    case MotionEvent.ACTION_DOWN:
                        touchDownTime = System.currentTimeMillis();
                        break;
                    case MotionEvent.ACTION_UP:
                        if(System.currentTimeMillis()-touchDownTime>5000){
                            SharedPrefrenceUtil.saveBoolean(DingjianKejiActivity.this,"isLocck",false);//解除锁定
                        }
                        break;
                }
                return true;
            }
        };
        tv_keji.setOnTouchListener(onTouchListener);
        View.OnClickListener listener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean isLock = SharedPrefrenceUtil.getBoolean(DingjianKejiActivity.this,"isLocck",true);
                if(!isLock){
                    startActivity(new Intent(DingjianKejiActivity.this,MainActivity.class));
                    DingjianKejiActivity.this.finish();
                }
            }
        };
        tv_caifu.setOnClickListener(listener);
    }
}
