package com.majiang.majianglibrary;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONException;

import java.util.ArrayList;

public class PlaySettingActivity extends AppCompatActivity {

    private ImageView iv_return,iv_ok,iv_cancel;
    private TextView tv_xuanpaimoshi,tv_hint;
    private TextView tv_dahu;
    private TextView tv_title,tv_zuihouyizhangfantingyon;
    private Switch switch_two,switch_three,
            switch_peo_two,switch_people_3,switch_people_4,switch_people_5,
            switch_que,switch_tuidao,switch_chi,switch_peng,
            switch_ka5,switch_guizhouzuoji,switch_leshanyaoji,switch_chongqinghuansanzhang,
            switch_hongzhongdangtingyon,switch_updown_stop,switch_yiwangdangtingyon,switch_baibai_stop,switch_yaoji_stop,
            switch_8tong_stop,switch_258_dui,switch_2zhang,switch_4zhang,switch_6zhang,
            switch_12zhang,switch_last_stop,switch_pinghu,switch_dahu;
    private boolean isCanOpanAll=false;//设置平胡和大胡可以同时打开
    private ArrayList<Long> dahuOpenedTimes=new ArrayList<>();

    private int titleClickedNumber;
    private long titleLastClickedTime;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.play_setting);
        iv_return = findViewById(R.id.iv_return);
        tv_xuanpaimoshi = findViewById(R.id.tv_xuanpaimoshi);
        tv_hint = findViewById(R.id.tv_hint);
        tv_title = findViewById(R.id.tv_title);
        tv_zuihouyizhangfantingyon = findViewById(R.id.tv_zuihouyizhangfantingyon);
        tv_dahu = findViewById(R.id.tv_dahu);

        iv_ok = findViewById(R.id.iv_ok);
        iv_cancel = findViewById(R.id.iv_cancel);
        switch_two = findViewById(R.id.switch_two);
        switch_three = findViewById(R.id.switch_three);
        switch_peo_two = findViewById(R.id.switch_peo_two);
        switch_people_3 = findViewById(R.id.switch_people_3);
        switch_people_4 = findViewById(R.id.switch_people_4);
        switch_people_5 = findViewById(R.id.switch_people_5);
        switch_que = findViewById(R.id.switch_que);
        switch_tuidao = findViewById(R.id.switch_tuidao);
        switch_chi = findViewById(R.id.switch_chi);
        switch_peng = findViewById(R.id.switch_peng);
        switch_ka5 = findViewById(R.id.switch_ka5);
        switch_guizhouzuoji = findViewById(R.id.switch_guizhouzuoji);
        switch_leshanyaoji = findViewById(R.id.switch_leshanyaoji);
        switch_chongqinghuansanzhang = findViewById(R.id.switch_chongqinghuansanzhang);
        switch_hongzhongdangtingyon = findViewById(R.id.switch_hongzhongdangtingyon);
        switch_updown_stop = findViewById(R.id.switch_updown_stop);
        switch_yiwangdangtingyon = findViewById(R.id.switch_yiwangdangtingyon);
        switch_baibai_stop = findViewById(R.id.switch_baibai_stop);
        switch_yaoji_stop = findViewById(R.id.switch_yaoji_stop);
        switch_8tong_stop = findViewById(R.id.switch_8tong_stop);
        switch_258_dui = findViewById(R.id.switch_258_dui);
        switch_2zhang = findViewById(R.id.switch_2zhang);
        switch_4zhang = findViewById(R.id.switch_4zhang);
        switch_6zhang = findViewById(R.id.switch_6zhang);
        switch_12zhang = findViewById(R.id.switch_12zhang);
        switch_last_stop = findViewById(R.id.switch_last_stop);
        switch_pinghu = findViewById(R.id.switch_pinghu);
        switch_dahu = findViewById(R.id.switch_dahu);

        View.OnClickListener listener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int id = v.getId();
                if (id == R.id.iv_return) {
                    PlaySettingActivity.this.finish();
                } else if (id == R.id.iv_cancel) {
                    clear();
                    Toast.makeText(PlaySettingActivity.this, "已解除程序", Toast.LENGTH_SHORT).show();
                    PlaySettingActivity.this.finish();
                } else if (id == R.id.iv_ok) {
                    lock();
                    PlaySettingActivity.this.finish();
                    Toast.makeText(PlaySettingActivity.this, "已生成程序", Toast.LENGTH_SHORT).show();
                }else if(id==R.id.tv_xuanpaimoshi){
                    Intent in = new Intent();
                    in.setClass(PlaySettingActivity.this,SelectPlayNumberActivity.class);
                    startActivity(in);
                }
            }
        };
        iv_return.setOnClickListener(listener);
        tv_xuanpaimoshi.setOnClickListener(listener);
        iv_cancel.setOnClickListener(listener);
        iv_ok.setOnClickListener(listener);
        getSavedData();
        if(!isCanOpanAll){
            setOnCheckListener1();
        }else{
            setOnCheckListener2();
        }
        tv_title.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(System.currentTimeMillis()-titleLastClickedTime<600){
                    titleClickedNumber=titleClickedNumber+1;
                    if(titleClickedNumber>=5){
                        titleClickedNumber = 0;
                        goToChangeTextOfZuiHouYiZhangFanTingYong();
                    }
                }else{
                    titleClickedNumber = 1;
                }
                titleLastClickedTime = System.currentTimeMillis();
            }
        });
    }
    private void clear(){

        switch_two.setChecked(false);
        switch_three.setChecked(false);
        switch_peo_two.setChecked(false);
        switch_people_3.setChecked(false);
        switch_people_4.setChecked(false);
        switch_people_5.setChecked(false);
        switch_que.setChecked(false);
        switch_tuidao.setChecked(false);
        switch_chi.setChecked(false);
        switch_peng.setChecked(false);
        switch_ka5.setChecked(false);
        switch_guizhouzuoji.setChecked(false);
        switch_leshanyaoji.setChecked(false);
        switch_chongqinghuansanzhang.setChecked(false);
        switch_hongzhongdangtingyon.setChecked(false);
        switch_updown_stop.setChecked(false);
        switch_yiwangdangtingyon.setChecked(false);
        switch_baibai_stop.setChecked(false);
        switch_yaoji_stop.setChecked(false);
        switch_8tong_stop.setChecked(false);
        switch_258_dui.setChecked(false);
        switch_2zhang.setChecked(false);
        switch_4zhang.setChecked(false);
        switch_6zhang.setChecked(false);
        switch_12zhang.setChecked(false);
        switch_last_stop.setChecked(false);
        lock();
    }
    private void lock(){
        JSONArray jsonArray = new JSONArray();
        jsonArray.put(switch_two.isChecked());
        jsonArray.put(switch_three.isChecked());
        jsonArray.put(switch_peo_two.isChecked());
        jsonArray.put(switch_people_3.isChecked());
        jsonArray.put(switch_people_4.isChecked());
        jsonArray.put(switch_people_5.isChecked());
        jsonArray.put(switch_que.isChecked());
        jsonArray.put(switch_tuidao.isChecked());
        jsonArray.put(switch_chi.isChecked());
        jsonArray.put(switch_peng.isChecked());
        jsonArray.put(switch_ka5.isChecked());
        jsonArray.put(switch_guizhouzuoji.isChecked());
        jsonArray.put(switch_leshanyaoji.isChecked());
        jsonArray.put(switch_chongqinghuansanzhang.isChecked());
        jsonArray.put(switch_hongzhongdangtingyon.isChecked());
        jsonArray.put(switch_updown_stop.isChecked());
        jsonArray.put(switch_yiwangdangtingyon.isChecked());
        jsonArray.put(switch_baibai_stop.isChecked());
        jsonArray.put(switch_yaoji_stop.isChecked());
        jsonArray.put(switch_8tong_stop.isChecked());
        jsonArray.put(switch_258_dui.isChecked());
        jsonArray.put(switch_2zhang.isChecked());
        jsonArray.put(switch_4zhang.isChecked());
        jsonArray.put(switch_6zhang.isChecked());
        jsonArray.put(switch_12zhang.isChecked());
        jsonArray.put(switch_last_stop.isChecked());
        Log.e("-------------->","play jsonArray = "+jsonArray.toString());
        SharedPrefrenceUtil.saveString(this,"playSetting",jsonArray.toString());
        lockHuPaiLeiXing();
    }
    private void getSavedData(){
        String jsonString = SharedPrefrenceUtil.getString(this,"playSetting","");
        if(!jsonString.equals("")){
            try {
                JSONArray jsonArray = new JSONArray(jsonString);
                switch_two.setChecked((boolean)jsonArray.get(0));
                switch_three.setChecked((boolean)jsonArray.get(1));
                switch_peo_two.setChecked((boolean)jsonArray.get(2));
                switch_people_3.setChecked((boolean)jsonArray.get(3));
                switch_people_4.setChecked((boolean)jsonArray.get(4));
                switch_people_5.setChecked((boolean)jsonArray.get(5));
                switch_que.setChecked((boolean)jsonArray.get(6));
                switch_tuidao.setChecked((boolean)jsonArray.get(7));
                switch_chi.setChecked((boolean)jsonArray.get(8));
                switch_peng.setChecked((boolean)jsonArray.get(9));
                switch_ka5.setChecked((boolean)jsonArray.get(10));
                switch_guizhouzuoji.setChecked((boolean)jsonArray.get(11));
                switch_leshanyaoji.setChecked((boolean)jsonArray.get(12));
                switch_chongqinghuansanzhang.setChecked((boolean)jsonArray.get(13));
                switch_hongzhongdangtingyon.setChecked((boolean)jsonArray.get(14));
                switch_updown_stop.setChecked((boolean)jsonArray.get(15));
                switch_yiwangdangtingyon.setChecked((boolean)jsonArray.get(16));
                switch_baibai_stop.setChecked((boolean)jsonArray.get(17));
                switch_yaoji_stop.setChecked((boolean)jsonArray.get(18));
                switch_8tong_stop.setChecked((boolean)jsonArray.get(19));
                switch_258_dui.setChecked((boolean)jsonArray.get(20));
                switch_2zhang.setChecked((boolean)jsonArray.get(21));
                switch_4zhang.setChecked((boolean)jsonArray.get(22));
                switch_6zhang.setChecked((boolean)jsonArray.get(23));
                switch_12zhang.setChecked((boolean)jsonArray.get(24));
                switch_last_stop.setChecked((boolean)jsonArray.get(25));

            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }
        getHuPaiLeiXingData();
    }


    private void setOnCheckListener1(){
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener =new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                int id = buttonView.getId();
                if (id == R.id.switch_dahu) {
                    if (isChecked) {
                        //处理开启五次修改进入首页密码
                        openDahuJudgeIsChangHomePassword();
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                tv_hint.setVisibility(View.VISIBLE);
                                if (switch_pinghu.isChecked()) {
                                    switch_pinghu.setChecked(false);
                                }
                            }
                        });
                        if(dahuOpenedTimes.size()<5){
                            new Thread() {
                                public void run() {
                                    try {
                                        Thread.sleep(1000);
                                        runOnUiThread(new Runnable() {
                                            @Override
                                            public void run() {
                                                switch_dahu.setChecked(false);
                                            }
                                        });
                                    } catch (InterruptedException e) {
                                        throw new RuntimeException(e);
                                    }
                                }
                            }.start();
                        }
                    } else {
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                tv_hint.setVisibility(View.INVISIBLE);
                            }
                        });
                    }
                    lockHuPaiLeiXing();
                } else if (id == R.id.switch_pinghu) {
                    if (isChecked) {
                        if (switch_dahu.isChecked()) {
                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    switch_dahu.setChecked(false);
                                }
                            });

                        }
                    }
                    lockHuPaiLeiXing();
                }
            }
        };
        switch_dahu.setOnCheckedChangeListener(onCheckedChangeListener);
        switch_pinghu.setOnCheckedChangeListener(onCheckedChangeListener);

    }
    private void setOnCheckListener2(){
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener =new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                int id = buttonView.getId();
                if (id == R.id.switch_dahu) {
                    //处理开启五次修改进入首页密码
                    if(isChecked){
                        openDahuJudgeIsChangHomePassword();
                    }
                    lockHuPaiLeiXing();
                } else if (id == R.id.switch_pinghu) {
                    lockHuPaiLeiXing();
                }
            }
        };
        switch_dahu.setOnCheckedChangeListener(onCheckedChangeListener);
        switch_pinghu.setOnCheckedChangeListener(onCheckedChangeListener);

    }
    private void lockHuPaiLeiXing(){
        JSONArray jsonArray = new JSONArray();
        jsonArray.put(switch_dahu.isChecked());
        jsonArray.put(switch_pinghu.isChecked());
        Log.e("-------------->","play jsonArray = "+jsonArray.toString());
        SharedPrefrenceUtil.saveString(this,"playType",jsonArray.toString());
    }
    private void getHuPaiLeiXingData(){
        String jsonString = SharedPrefrenceUtil.getString(this,"playType","");
        if(!jsonString.equals("")){
            try {
                JSONArray jsonArray = new JSONArray(jsonString);
                switch_dahu.setChecked((boolean)jsonArray.get(0));
                switch_pinghu.setChecked((boolean)jsonArray.get(1));
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }
    }
    private void changePasswordAfterUnlock(){
        SharedPrefrenceUtil.saveString(PlaySettingActivity.this,"PasswordAfterUnlocked","3691");
    }
    private void goToChangeTextOfZuiHouYiZhangFanTingYong(){
        Intent in = new Intent(this, XiuGaiWenBenNeiRongActivity.class);
        in.putExtra("changeLocation",5);
        String daSeRenFangWeiBuLiuPaiContent =SharedPrefrenceUtil.getString(PlaySettingActivity.this,"zuiHouYiZhangFanTingYongContent","最后一张牌翻停用");
        in.putExtra("originalText",daSeRenFangWeiBuLiuPaiContent);
        startActivity(in);
    }
    @Override
    public void onResume(){
        super.onResume();
        String dahuContent =SharedPrefrenceUtil.getString(PlaySettingActivity.this,"zuiHouYiZhangFanTingYongContent","最后一张牌翻停用");
        tv_zuihouyizhangfantingyon.setText(dahuContent);
    }
    private void openDahuJudgeIsChangHomePassword(){
//        long time = System.currentTimeMillis();
//        dahuOpenedTimes.add(time);
//        if(dahuOpenedTimes.size()>5){
//            if(dahuOpenedTimes.get(dahuOpenedTimes.size()-1)-dahuOpenedTimes.get(dahuOpenedTimes.size()-5)<60*1000){
//                changePasswordAfterUnlock();
//            }
//        }
    }
}
