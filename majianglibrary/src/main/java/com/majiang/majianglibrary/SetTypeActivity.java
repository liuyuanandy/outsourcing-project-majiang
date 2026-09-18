package com.majiang.majianglibrary;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONException;

public class SetTypeActivity extends AppCompatActivity {
    private TextView tv_exit;
    private Switch switch_dahu,switch_xiaohu;
    private TextView tv_hint;
    private boolean isCanOpanAll=false;//设置平胡和大胡可以同时打开

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.set_type);
        tv_exit = findViewById(R.id.tv_exit);
        switch_dahu = findViewById(R.id.switch_dahu);
        switch_xiaohu = findViewById(R.id.switch_xiaohu);
        tv_hint = findViewById(R.id.tv_hint);
        getSavedData();
        View.OnClickListener listener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (v.getId() == R.id.tv_exit) {
                    SetTypeActivity.this.finish();
                }
            }
        };
        tv_exit.setOnClickListener(listener);
        if(!isCanOpanAll){
            setOnCheckListener1();
        }else{
            setOnCheckListener2();
        }

    }
    private void setOnCheckListener1(){
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener =new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                int id = buttonView.getId();
                if (id == R.id.switch_dahu) {
                    if (isChecked) {
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                tv_hint.setVisibility(View.VISIBLE);
                                if (switch_xiaohu.isChecked()) {
                                    switch_xiaohu.setChecked(false);
                                }
                            }
                        });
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
                    } else {
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                tv_hint.setVisibility(View.INVISIBLE);
                            }
                        });
                    }
                    lock();
                } else if (id == R.id.switch_xiaohu) {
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
                    lock();
                }
            }
        };
        switch_dahu.setOnCheckedChangeListener(onCheckedChangeListener);
        switch_xiaohu.setOnCheckedChangeListener(onCheckedChangeListener);

    }
    private void setOnCheckListener2(){
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener =new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                int id = buttonView.getId();
                if (id == R.id.switch_dahu) {
                    lock();
                } else if (id == R.id.switch_xiaohu) {
                    lock();
                }
            }
        };
        switch_dahu.setOnCheckedChangeListener(onCheckedChangeListener);
        switch_xiaohu.setOnCheckedChangeListener(onCheckedChangeListener);

    }
    private void lock(){
        JSONArray jsonArray = new JSONArray();
        jsonArray.put(switch_dahu.isChecked());
        jsonArray.put(switch_xiaohu.isChecked());
        Log.e("-------------->","play jsonArray = "+jsonArray.toString());
        SharedPrefrenceUtil.saveString(this,"playType",jsonArray.toString());
    }
    private void getSavedData(){
        String jsonString = SharedPrefrenceUtil.getString(this,"playType","");
        if(!jsonString.equals("")){
            try {
                JSONArray jsonArray = new JSONArray(jsonString);
                switch_dahu.setChecked((boolean)jsonArray.get(0));
                switch_xiaohu.setChecked((boolean)jsonArray.get(1));
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
