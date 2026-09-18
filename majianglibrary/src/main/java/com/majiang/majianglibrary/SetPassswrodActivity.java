package com.majiang.majianglibrary;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SetPassswrodActivity extends AppCompatActivity {

    private ImageView iv_return;
    private EditText et_password;
    private TextView tv_sure;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_set_password);
        iv_return = findViewById(R.id.iv_return);
        et_password = findViewById(R.id.et_password);
        tv_sure = findViewById(R.id.tv_sure);
        View.OnClickListener listener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int id = v.getId();
                if (id == R.id.iv_return) {
                    SetPassswrodActivity.this.finish();
                } else if (id == R.id.tv_sure) {
                    setPassword();
                }

            }
        };
        iv_return.setOnClickListener(listener);
        tv_sure.setOnClickListener(listener);
    }
    private void setPassword(){
        String inputStr = et_password.getText().toString().trim();
        if(inputStr.equals("")){
            Toast.makeText(this, "请输入密码", Toast.LENGTH_SHORT).show();
            return;
        }
        SharedPrefrenceUtil.saveString(SetPassswrodActivity.this,"password",inputStr);
        Toast.makeText(this, "密码设置成功", Toast.LENGTH_SHORT).show();
        finish();
    }
}
