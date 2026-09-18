package com.temp.shepin;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private TextView tv_cancel,tv_sure;
    private EditText et_input;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login);
        ImmerseLayoutUtil.setImmerseLayout(this,findViewById(R.id.main));
        et_input = findViewById(R.id.et_input);
        tv_cancel = findViewById(R.id.tv_cancel);
        tv_sure = findViewById(R.id.tv_sure);
        View.OnClickListener listener = new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                switch (view.getId()){
                    case R.id.tv_cancel:
                        finish();
                        break;
                    case R.id.tv_sure:
                        login();

                        break;
                }
            }
        };
        tv_cancel.setOnClickListener(listener);
        tv_sure.setOnClickListener(listener);

    }
    private void login(){
        String input = et_input.getText().toString().trim();
        if(input.equals("")){
            Toast.makeText(this,"请输入登录密码",Toast.LENGTH_SHORT).show();
        }else if(input.equals("518618")){
            Intent in = new Intent();
            in.setClass(LoginActivity.this,SelectCardTypeActivity.class);
            startActivity(in);
            finish();
        }else{
            Toast.makeText(this,"登录密码错误",Toast.LENGTH_SHORT).show();
        }

    }
}
