package com.my.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.majiang.majianglibrary.DaseSettingActivity;
import com.majiang.majianglibrary.JiShuZiXunActivity;
import com.majiang.majianglibrary.LocationSettingActivity;
import com.majiang.majianglibrary.PasswordInputActivity;
import com.majiang.majianglibrary.PlaySettingActivity;
import com.majiang.majianglibrary.SelectPlayNumberActivity;
import com.majiang.majianglibrary.SetTypeActivity;
import com.majiang.majianglibrary.scale.FrameLayoutUtil;
import com.majiang.majianglibrary.scale.ScreenUtil;
import com.my.dingjiankeji.R;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private TextView tv_pindian_1,tv_pindian_2,tv_pindian_3,tv_pindian_4,tv_number_setting,tv_play_setting,tv_dase_setting,tv_location_setting,
                tv_type,tv_mianfeishengji,tv_xuzhi,tv_jihuo_mode;
    private View v_pindian_1,v_pindian_2,v_pindian_3,v_pindian_4,v_number_setting,v_play_setting,v_dase_setting,v_location_setting,
            v_type,v_jihuo_mode,v_mianfeishengji,v_xuzhi;
    private ImageView iv_pindian_1,iv_pindian_2,iv_pindian_3,iv_pindian_4;
    private ArrayList<View> scaleViews = new ArrayList<>();
    private ArrayList<View> scaleTextViews = new ArrayList<>();
    private FrameLayoutUtil frameLayoutUtil = new FrameLayoutUtil();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        ScreenUtil.setLayoutNum(this);
        tv_pindian_1 = findViewById(R.id.tv_pindian_1);
        tv_pindian_2 = findViewById(R.id.tv_pindian_2);
        tv_pindian_3 = findViewById(R.id.tv_pindian_3);
        tv_pindian_4 = findViewById(R.id.tv_pindian_4);

        tv_number_setting = findViewById(R.id.tv_number_setting);
        tv_play_setting = findViewById(R.id.tv_play_setting);
        tv_dase_setting = findViewById(R.id.tv_dase_setting);
        tv_location_setting = findViewById(R.id.tv_location_setting);

        tv_type = findViewById(R.id.tv_type);
        tv_mianfeishengji = findViewById(R.id.tv_mianfeishengji);
        tv_xuzhi = findViewById(R.id.tv_xuzhi);
        tv_jihuo_mode = findViewById(R.id.tv_jihuo_mode);

        v_pindian_1 = findViewById(R.id.v_pindian_1);
        v_pindian_2 = findViewById(R.id.v_pindian_2);
        v_pindian_3 = findViewById(R.id.v_pindian_3);
        v_pindian_4 = findViewById(R.id.v_pindian_4);

        v_number_setting = findViewById(R.id.v_number_setting);
        v_play_setting = findViewById(R.id.v_play_setting);
        v_dase_setting = findViewById(R.id.v_dase_setting);
        v_location_setting = findViewById(R.id.v_location_setting);
        v_type = findViewById(R.id.v_type);
        v_jihuo_mode = findViewById(R.id.v_jihuo_mode);
        v_mianfeishengji = findViewById(R.id.v_mianfeishengji);
        v_xuzhi = findViewById(R.id.v_xuzhi);

        iv_pindian_1 = findViewById(R.id.iv_pindian_1);
        iv_pindian_2 = findViewById(R.id.iv_pindian_2);
        iv_pindian_3 = findViewById(R.id.iv_pindian_3);
        iv_pindian_4 = findViewById(R.id.iv_pindian_4);

        setScaleViews();
        View.OnClickListener listener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                switch (v.getId()){
                    case R.id.tv_number_setting:
                        startActivity(new Intent(MainActivity.this, SelectPlayNumberActivity.class));
                        break;
                    case R.id.tv_play_setting:
                        jumpToActivity(PlaySettingActivity.class);
                        break;
                    case R.id.tv_dase_setting:
                        jumpToActivity(DaseSettingActivity.class);
                        break;
                    case R.id.tv_location_setting:
                        jumpToActivity(LocationSettingActivity.class);
                        break;
                    case R.id.tv_type:
                        jumpToActivity(SetTypeActivity.class);
                        break;
                    case R.id.tv_mianfeishengji:
                        Intent mianfeishengji  = new Intent();
                        mianfeishengji.setClass(MainActivity.this, JiShuZiXunActivity.class);
                        mianfeishengji.putExtra("type",1);
                        startActivity(mianfeishengji);
                        break;
                    case R.id.tv_xuzhi:
                        Intent in  = new Intent();
                        in.setClass(MainActivity.this,JiShuZiXunActivity.class);
                        in.putExtra("type",2);
                        startActivity(in);
                        break;

                    case R.id.v_pindian_1:
                        pindian(0);
                        break;
                    case R.id.v_pindian_2:
                        pindian(1);
                        break;
                    case R.id.v_pindian_3:
                        pindian(2);
                        break;
                    case R.id.v_pindian_4:
                        pindian(3);
                        break;
                    case R.id.tv_jihuo_mode:
                        jumpToActivity(PasswordInputActivity.class);
                        break;
                }
            }
        };
        tv_number_setting.setOnClickListener(listener);
        tv_play_setting.setOnClickListener(listener);
        tv_location_setting.setOnClickListener(listener);
        tv_dase_setting.setOnClickListener(listener);

        tv_type.setOnClickListener(listener);
        tv_mianfeishengji.setOnClickListener(listener);
        tv_xuzhi.setOnClickListener(listener);

        tv_jihuo_mode.setOnClickListener(listener);
        v_pindian_1.setOnClickListener(listener);
        v_pindian_2.setOnClickListener(listener);
        v_pindian_3.setOnClickListener(listener);
        v_pindian_4.setOnClickListener(listener);
    }
    private void setScaleViews(){
        scaleViews.add(v_pindian_1);
        scaleViews.add(v_pindian_2);
        scaleViews.add(v_pindian_3);
        scaleViews.add(v_pindian_4);
        scaleViews.add(v_number_setting);
        scaleViews.add(v_play_setting);
        scaleViews.add(v_dase_setting);
        scaleViews.add(v_location_setting);
        scaleViews.add(v_type);
        scaleViews.add(v_jihuo_mode);
        scaleViews.add(v_mianfeishengji);
        scaleViews.add(v_xuzhi);
        scaleViews.add(iv_pindian_1);
        scaleViews.add(iv_pindian_2);
        scaleViews.add(iv_pindian_3);
        scaleViews.add(iv_pindian_4);
        scaleTextViews.add(tv_pindian_1);
        scaleTextViews.add(tv_pindian_2);
        scaleTextViews.add(tv_pindian_3);
        scaleTextViews.add(tv_pindian_4);

        scaleTextViews.add(tv_number_setting);
        scaleTextViews.add(tv_play_setting);
        scaleTextViews.add(tv_dase_setting);
        scaleTextViews.add(tv_location_setting);
        scaleTextViews.add(tv_type);
        scaleTextViews.add(tv_mianfeishengji);
        scaleTextViews.add(tv_xuzhi);
        scaleTextViews.add(tv_jihuo_mode);
        frameLayoutUtil.scale(scaleViews, frameLayoutUtil.X_CENTER, frameLayoutUtil.Y_TOP);
        frameLayoutUtil.scale(scaleTextViews, frameLayoutUtil.X_CENTER, frameLayoutUtil.Y_TOP, frameLayoutUtil.TYPE_TEXT_VIEW);

    }
    private void jumpToActivity(Class<?> myclass){
        Intent in  = new Intent();
        in.setClass(MainActivity.this,myclass);
        startActivity(in);
    }
    private void pindian(int position){
        iv_pindian_1.setImageResource(com.majiang.majianglibrary.R.mipmap.pingdian01_unselected);
        iv_pindian_2.setImageResource(com.majiang.majianglibrary.R.mipmap.pingdian02_unselected);
        iv_pindian_3.setImageResource(com.majiang.majianglibrary.R.mipmap.pingdian03_unselected);
        iv_pindian_4.setImageResource(com.majiang.majianglibrary.R.mipmap.pingdian04_unselected);
        tv_pindian_1.setTextColor(getResources().getColor(com.majiang.majianglibrary.R.color.white));
        tv_pindian_2.setTextColor(getResources().getColor(com.majiang.majianglibrary.R.color.white));
        tv_pindian_3.setTextColor(getResources().getColor(com.majiang.majianglibrary.R.color.white));
        tv_pindian_4.setTextColor(getResources().getColor(com.majiang.majianglibrary.R.color.white));

        switch (position){
            case 0:
                tv_pindian_1.setTextColor(getResources().getColor(com.majiang.majianglibrary.R.color.selected));
                iv_pindian_1.setImageResource(com.majiang.majianglibrary.R.mipmap.pingdian01_selected);
                break;
            case 1:
                tv_pindian_2.setTextColor(getResources().getColor(com.majiang.majianglibrary.R.color.selected));
                iv_pindian_2.setImageResource(com.majiang.majianglibrary.R.mipmap.pingdian02_selected);
                break;
            case 2:
                tv_pindian_3.setTextColor(getResources().getColor(com.majiang.majianglibrary.R.color.selected));
                iv_pindian_3.setImageResource(com.majiang.majianglibrary.R.mipmap.pingdian03_selected);
                break;
            case 3:
                tv_pindian_4.setTextColor(getResources().getColor(com.majiang.majianglibrary.R.color.selected));
                iv_pindian_4.setImageResource(com.majiang.majianglibrary.R.mipmap.pingdian04_selected);
                break;
        }
    }
}