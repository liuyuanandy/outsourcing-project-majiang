package com.example.wenzibianji;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.majiang.majianglibrary.SharedPrefrenceUtil;


public class JisuanjiActivity extends AppCompatActivity {

    private EditText et_content;
    private TextView tv_return;
    private TextView tv_ac,tv_c,tv_percent,tv_chu,tv_7,tv_8,tv_9,tv_cheng,
            tv_4,tv_5,tv_6,tv_jian,tv_1,tv_2,tv_3,tv_jia,
            tv_0,tv_dian,tv_dengyu;

    private final String lockedPassword = "625371";//锁定时的密码
    private final String defaultPasswordAfterUnlocked="5371";//解除锁定后的默认密码

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.jisuanji);
        tv_return = findViewById(R.id.tv_return);
        et_content = findViewById(R.id.et_content);
        tv_ac = findViewById(R.id.tv_ac);
        tv_c = findViewById(R.id.tv_c);
        tv_percent = findViewById(R.id.tv_percent);
        tv_chu = findViewById(R.id.tv_chu);
        tv_7 = findViewById(R.id.tv_7);
        tv_8 = findViewById(R.id.tv_8);
        tv_9 = findViewById(R.id.tv_9);
        tv_cheng = findViewById(R.id.tv_cheng);
        tv_4 = findViewById(R.id.tv_4);
        tv_5 = findViewById(R.id.tv_5);
        tv_6 = findViewById(R.id.tv_6);
        tv_jian = findViewById(R.id.tv_jian);
        tv_1 = findViewById(R.id.tv_1);
        tv_2 = findViewById(R.id.tv_2);
        tv_3 = findViewById(R.id.tv_3);
        tv_jia = findViewById(R.id.tv_jia);
        tv_0 = findViewById(R.id.tv_0);
        tv_dian = findViewById(R.id.tv_dian);
        tv_dengyu = findViewById(R.id.tv_dengyu);
        View.OnClickListener listener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                switch (v.getId()) {
                    case R.id.tv_return:
                        JisuanjiActivity.this.finish();
                        break;
                    case R.id.tv_ac:
                        clearAllEditData();
                        break;
                    case R.id.tv_c:
                        clearOneLetterEditData();
                        break;
                    case R.id.tv_percent:
                        addEditData("%");
                        break;
                    case R.id.tv_chu:
                        addEditData("÷");
                        break;
                    case R.id.tv_7:
                        addEditData("7");
                        break;
                    case R.id.tv_8:
                        addEditData("8");
                        break;
                    case R.id.tv_9:
                        addEditData("9");
                        break;
                    case R.id.tv_cheng:
                        addEditData("×");
                        break;
                    case R.id.tv_4:
                        addEditData("4");
                        break;
                    case R.id.tv_5:
                        addEditData("5");
                        break;
                    case R.id.tv_6:
                        addEditData("6");
                        break;
                    case R.id.tv_jian:
                        addEditData("－");
                        break;
                    case R.id.tv_1:
                        addEditData("1");
                        break;
                    case R.id.tv_2:
                        addEditData("2");
                        break;
                    case R.id.tv_3:
                        addEditData("3");
                        break;
                    case R.id.tv_jia:
                        addEditData("＋");
                        break;
                    case R.id.tv_0:
                        addEditData("0");
                        break;
                    case R.id.tv_dian:
                        addEditData(".");
                        break;
                    case R.id.tv_dengyu:
                        addEditData("=");
                        break;
                }
            }
        };
        tv_return.setOnClickListener(listener);
        tv_ac.setOnClickListener(listener);
        tv_c.setOnClickListener(listener);
        tv_percent.setOnClickListener(listener);
        tv_chu.setOnClickListener(listener);
        tv_7.setOnClickListener(listener);
        tv_8.setOnClickListener(listener);
        tv_9.setOnClickListener(listener);
        tv_cheng.setOnClickListener(listener);
        tv_4.setOnClickListener(listener);
        tv_5.setOnClickListener(listener);
        tv_6.setOnClickListener(listener);
        tv_jian.setOnClickListener(listener);
        tv_1.setOnClickListener(listener);
        tv_2.setOnClickListener(listener);
        tv_3.setOnClickListener(listener);
        tv_jia.setOnClickListener(listener);
        tv_0.setOnClickListener(listener);
        tv_dian.setOnClickListener(listener);
        tv_dengyu.setOnClickListener(listener);
        et_content.setEnabled(false);
    }

    private void addEditData(String data){
        //检测键盘按键是否是锁定状态
        String str = this.et_content.getText().toString();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(data);
        et_content.setText(sb.toString());
        et_content.setSelection(str.length() + data.length());
        if (SharedPrefrenceUtil.getBoolean(this, "isLocck", true))
        {
            if (!sb.toString().equals(lockedPassword))
                return;
            SharedPrefrenceUtil.saveBoolean(this, "isLocck", false);
            return;
        }
        if (!sb.toString().equals(defaultPasswordAfterUnlocked))
            return;
        Intent in = new Intent();
        in.setClass(this, MainActivity.class);
        startActivity(in);
        finish();

    }
    private void clearAllEditData(){
        et_content.setText("");
    }
    private void clearOneLetterEditData(){
        String editStr = et_content.getText().toString();
        if(editStr.length()>0){
            et_content.setText(editStr.substring(0,editStr.length()-1));
        }
    }
}
