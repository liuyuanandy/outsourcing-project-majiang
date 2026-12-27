package com.majiang.majianglibrary;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ChangePasswordActivity extends AppCompatActivity {

    private ImageView iv_return;
    private EditText et_password;
    private TextView tv_sure;
    private long lastClickTime;
    int type = 1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_change_password);
        iv_return = findViewById(R.id.iv_return);
        et_password = findViewById(R.id.et_password);
        tv_sure = findViewById(R.id.tv_sure);
        type = this.getIntent().getIntExtra("type",1);
        View.OnClickListener listener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int id = v.getId();
                if (id == R.id.iv_return) {
                    ChangePasswordActivity.this.finish();
                }
                else if (id == R.id.tv_sure) {
                    changePassword();
                }

            }
        };
//        tv_title.setOnClickListener(listener);
        iv_return.setOnClickListener(listener);
        tv_sure.setOnClickListener(listener);
    }
    private void changePassword(){
        String inputStr = et_password.getText().toString().trim();
        if(inputStr.length()<4){
            Toast.makeText(this,"请输入至少四位数的密码",Toast.LENGTH_SHORT).show();
            return;
        }
        if(type==1){
            SharedPrefrenceUtil.saveString(ChangePasswordActivity.this,"PasswordAfterUnlocked",inputStr);

        }else{
            SharedPrefrenceUtil.saveString(ChangePasswordActivity.this,"PasswordAfterUnlocked2",inputStr);
        }
        finish();
    }
}
