package com.majiang.majianglibrary;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class PhoneNumberSetActivity extends AppCompatActivity {

    private ImageView iv_return;
    private EditText et_phone;
    private TextView tv_title,tv_sure,tv_hint;


    private long lastClickTime;
    private int clickNumber=0;//
    private final int needClickNumber = 10;//需要点击多少次，才能开启设置密码
    private final String defaultPassword ="51720386";//默认授权码
    private final String defaultPasswordAfterFirstJihuo = "2580";//首次激活后的授权码
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_set_phone_number);
        iv_return = findViewById(R.id.iv_return);
        et_phone = findViewById(R.id.et_phone);
        tv_title = findViewById(R.id.tv_title);
        tv_sure = findViewById(R.id.tv_sure);
        tv_hint = findViewById(R.id.tv_hint);
        View.OnClickListener listener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int id = v.getId();
                if (id == R.id.iv_return) {
                    PhoneNumberSetActivity.this.finish();
                } else if (id == R.id.tv_sure) {
                    save();
                }
            }
        };
//        tv_title.setOnClickListener(listener);
        iv_return.setOnClickListener(listener);
        tv_sure.setOnClickListener(listener);


    }
    private void save(){
        String inputStr = et_phone.getText().toString().trim();
        if(inputStr.length()==11){
            SharedPrefrenceUtil.saveString(PhoneNumberSetActivity.this,"usePeoplePheneNumber",inputStr);
            finish();
        }else{
            Toast.makeText(this, "请输入11位手机号", Toast.LENGTH_SHORT).show();
        }
    }
}
