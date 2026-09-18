package com.majiang.majianglibrary;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONException;

public class DaseSettingActivity extends AppCompatActivity {

    private ImageView iv_return,iv_ok,iv_cancel;
    private TextView tv_title,tv_daserenfangwenbuliupai;
    private Switch switch_zongding,switch_zongqu,switch_dading,switch_dana,
            switch_xiaoding,switch_xiaona,switch_dayici,switch_daliangce,
            switch_hong,switch_lan,
            switch_one_sezi,switch_two_sezi,
            switch_not_huji,switch_not_suiji,
            switch_back_get,switch_location_unkeep;

    private int daSeRenFangWeiBuLiuPaiClickedNumber;
    private long daSeRenFangWeiBuLiuPaiLastClickedTime;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dase_setting);
        iv_return = findViewById(R.id.iv_return);
        iv_ok = findViewById(R.id.iv_ok);
        iv_cancel = findViewById(R.id.iv_cancel);
        tv_title = findViewById(R.id.tv_title);
        tv_daserenfangwenbuliupai = findViewById(R.id.tv_daserenfangwenbuliupai);

        switch_zongding = findViewById(R.id.switch_zongding);
        switch_zongqu = findViewById(R.id.switch_zongqu);
        switch_dading = findViewById(R.id.switch_dading);
        switch_dana = findViewById(R.id.switch_dana);
        switch_xiaoding = findViewById(R.id.switch_xiaoding);
        switch_xiaona = findViewById(R.id.switch_xiaona);
        switch_dayici = findViewById(R.id.switch_dayici);
        switch_daliangce = findViewById(R.id.switch_daliangce);
        switch_hong = findViewById(R.id.switch_hong);
        switch_lan = findViewById(R.id.switch_lan);
        switch_one_sezi = findViewById(R.id.switch_one_sezi);
        switch_two_sezi = findViewById(R.id.switch_two_sezi);
        switch_not_huji = findViewById(R.id.switch_not_huji);
        switch_not_suiji = findViewById(R.id.switch_not_suiji);
        switch_back_get = findViewById(R.id.switch_back_get);
        switch_location_unkeep = findViewById(R.id.switch_location_unkeep);

        View.OnClickListener listener = new View.OnClickListener() {
            @SuppressLint("NonConstantResourceId")
            @Override
            public void onClick(View v) {
                int id = v.getId();
                if (id == R.id.iv_return) {
                    DaseSettingActivity.this.finish();
                } else if (id == R.id.iv_cancel) {
                    clear();
                    DaseSettingActivity.this.finish();
                    Toast.makeText(DaseSettingActivity.this, "已解除程序", Toast.LENGTH_SHORT).show();
                } else if (id == R.id.iv_ok) {
                    lock();
                    DaseSettingActivity.this.finish();
                    Toast.makeText(DaseSettingActivity.this, "已生成程序", Toast.LENGTH_SHORT).show();
                }
            }
        };
        iv_return.setOnClickListener(listener);
        iv_ok.setOnClickListener(listener);
        iv_cancel.setOnClickListener(listener);
        getSavedData();

        tv_title.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(System.currentTimeMillis()-daSeRenFangWeiBuLiuPaiLastClickedTime<600){
                    daSeRenFangWeiBuLiuPaiClickedNumber=daSeRenFangWeiBuLiuPaiClickedNumber+1;
                    if(daSeRenFangWeiBuLiuPaiClickedNumber>=5){
                        daSeRenFangWeiBuLiuPaiClickedNumber = 0;
                        gotoChangeDaSeRenFangWeiBuLiuPaiContent();
                    }
                }else{
                    daSeRenFangWeiBuLiuPaiClickedNumber = 1;
                }
                daSeRenFangWeiBuLiuPaiLastClickedTime = System.currentTimeMillis();
            }
        });
    }
    private void clear(){
        switch_zongding.setChecked(false);
        switch_zongqu.setChecked(false);
        switch_dading.setChecked(false);
        switch_dana.setChecked(false);
        switch_xiaoding.setChecked(false);
        switch_xiaona.setChecked(false);
        switch_dayici.setChecked(false);
        switch_daliangce.setChecked(false);
        switch_hong.setChecked(false);
        switch_lan.setChecked(false);
        switch_one_sezi.setChecked(false);
        switch_two_sezi.setChecked(false);
        switch_not_huji.setChecked(false);
        switch_not_suiji.setChecked(false);
        switch_back_get.setChecked(false);
        switch_location_unkeep.setChecked(false);

        lock();
    }
    private void lock(){
        JSONArray jsonArray = new JSONArray();
        jsonArray.put(switch_zongding.isChecked());
        jsonArray.put(switch_zongqu.isChecked());
        jsonArray.put(switch_dading.isChecked());
        jsonArray.put(switch_dana.isChecked());
        jsonArray.put(switch_xiaoding.isChecked());
        jsonArray.put(switch_xiaona.isChecked());
        jsonArray.put(switch_dayici.isChecked());
        jsonArray.put(switch_daliangce.isChecked());
        jsonArray.put(switch_hong.isChecked());
        jsonArray.put(switch_lan.isChecked());
        jsonArray.put(switch_one_sezi.isChecked());
        jsonArray.put(switch_two_sezi.isChecked());
        jsonArray.put(switch_not_huji.isChecked());
        jsonArray.put(switch_not_suiji.isChecked());
        jsonArray.put(switch_back_get.isChecked());
        jsonArray.put(switch_location_unkeep.isChecked());
        Log.e("-------------->","dase jsonArray = "+jsonArray.toString());
        SharedPrefrenceUtil.saveString(this,"daseSetting",jsonArray.toString());
    }
    private void getSavedData(){
        String jsonString = SharedPrefrenceUtil.getString(this,"daseSetting","");
        if(!jsonString.equals("")){
            try {
                JSONArray jsonArray = new JSONArray(jsonString);
                switch_zongding.setChecked((boolean)jsonArray.get(0));
                switch_zongqu.setChecked((boolean)jsonArray.get(1));
                switch_dading.setChecked((boolean)jsonArray.get(2));
                switch_dana.setChecked((boolean)jsonArray.get(3));
                switch_xiaoding.setChecked((boolean)jsonArray.get(4));
                switch_xiaona.setChecked((boolean)jsonArray.get(5));
                switch_dayici.setChecked((boolean)jsonArray.get(6));
                switch_daliangce.setChecked((boolean)jsonArray.get(7));
                switch_hong.setChecked((boolean)jsonArray.get(8));
                switch_lan.setChecked((boolean)jsonArray.get(9));
                switch_one_sezi.setChecked((boolean)jsonArray.get(10));
                switch_two_sezi.setChecked((boolean)jsonArray.get(11));
                switch_not_huji.setChecked((boolean)jsonArray.get(12));
                switch_not_suiji.setChecked((boolean)jsonArray.get(13));
                switch_back_get.setChecked((boolean)jsonArray.get(14));
                switch_location_unkeep.setChecked((boolean)jsonArray.get(15));
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private void gotoChangeDaSeRenFangWeiBuLiuPaiContent(){
        Intent in = new Intent(this, XiuGaiWenBenNeiRongActivity.class);
        in.putExtra("changeLocation",2);
        String daSeRenFangWeiBuLiuPaiContent =SharedPrefrenceUtil.getString(DaseSettingActivity.this,"daSeRenFangWeiBuLiuPaiContent","打色认方位不留牌");
        in.putExtra("originalText",daSeRenFangWeiBuLiuPaiContent);
        startActivity(in);
    }
    @Override
    public void onResume(){
        super.onResume();
        String dahuContent =SharedPrefrenceUtil.getString(DaseSettingActivity.this,"daSeRenFangWeiBuLiuPaiContent","打色认方位不留牌");
        tv_daserenfangwenbuliupai.setText(dahuContent);
    }
}
