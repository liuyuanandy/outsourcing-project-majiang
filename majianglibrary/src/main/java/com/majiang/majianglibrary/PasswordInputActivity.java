package com.majiang.majianglibrary;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.majiang.majianglibrary.dialog.OneButtonDialogFragment;
import com.majiang.majianglibrary.dialog.TwoButtonDialogFragment;

import androidx.appcompat.app.AppCompatActivity;

public class PasswordInputActivity extends AppCompatActivity {

    private ImageView iv_return;
    private EditText et_password;
    private TextView tv_title,tv_jihuo_mode,tv_hint;


    private long lastClickTime;
    private int clickNumber=0;//
    private final int needClickNumber = 10;//需要点击多少次，才能开启设置密码
    private final String defaultPassword ="51720386";//默认授权码
    private final String defaultPasswordAfterFirstJihuo = "666";//首次激活后的授权码

    private OneButtonDialogFragment oneButtonDialogFragment;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_password);
        iv_return = findViewById(R.id.iv_return);
        et_password = findViewById(R.id.et_password);
        tv_title = findViewById(R.id.tv_title);
        tv_jihuo_mode = findViewById(R.id.tv_jihuo_mode);
        tv_hint = findViewById(R.id.tv_hint);
        View.OnClickListener listener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int id = v.getId();
                if (id == R.id.tv_title) {
                    judgeIsJumpToSetPassword();
                } else if (id == R.id.iv_return) {
                    PasswordInputActivity.this.finish();
                }
//                else if (id == R.id.tv_jihuo_mode) {
//                    jiHuo();
//                }

            }
        };
//        tv_title.setOnClickListener(listener);
        iv_return.setOnClickListener(listener);
//        tv_jihuo_mode.setOnClickListener(listener);
        tv_jihuo_mode.setOnTouchListener(new View.OnTouchListener() {
            private long timeActionDown;
            @SuppressLint("ClickableViewAccessibility")
            @Override
            public boolean onTouch(View view, MotionEvent motionEvent) {
                switch (motionEvent.getAction()){
                    case MotionEvent.ACTION_DOWN:
                        timeActionDown =System.currentTimeMillis();
                        break;
                    case MotionEvent.ACTION_UP:
                        long timeTouched = System.currentTimeMillis()-timeActionDown;
                        Log.e("------------>","timeTouched  = "+timeTouched);
                        if(timeTouched<5000){//点击事件
                            jiHuo();
                        }else{//长按事件
                            SharedPrefrenceUtil.saveInt(PasswordInputActivity.this,"unSinStarNum",0);
                            tv_hint.setVisibility(View.GONE);
                        }
                        break;
                }
                return true;
            }
        });


    }
    private void jiHuo(){
        String inputStr = et_password.getText().toString().trim();
        String password = SharedPrefrenceUtil.getString(PasswordInputActivity.this,"password",defaultPassword);
        if(inputStr.startsWith(password)){
            if(password.startsWith(defaultPassword)){
                SharedPrefrenceUtil.saveString(PasswordInputActivity.this,"password",defaultPasswordAfterFirstJihuo);
            }
            String sinedString = SharedPrefrenceUtil.getString(PasswordInputActivity.this,"signature1","");
            if(sinedString.equals("")){
                int unSinStarNum = SharedPrefrenceUtil.getInt(PasswordInputActivity.this,"unSinStarNum",0);
                SharedPrefrenceUtil.saveInt(PasswordInputActivity.this,"unSinStarNum",unSinStarNum+1);
                if(unSinStarNum>=3){
                    tv_hint.setVisibility(View.VISIBLE);
                    return;
                }
            }else{
                //显示弹窗
                oneButtonDialogFragment = showOneButtonDialog();
                return;
            }
            startRun();
        }else{
            Toast.makeText(this, "授权码不正确", Toast.LENGTH_SHORT).show();
        }
    }
    private void judgeIsJumpToSetPassword(){
        long timeNow = System.currentTimeMillis();
        long timeSpace = timeNow-lastClickTime;
        lastClickTime = timeNow;
        if(timeSpace<1000){
            clickNumber++;
        }else{
            clickNumber=1;
        }
        if(clickNumber>=needClickNumber){
            clickNumber=0;
            Intent in = new Intent();
            in.setClass(PasswordInputActivity.this,SetPassswrodActivity.class);
            startActivity(in);
        }
    }
    private OneButtonDialogFragment showOneButtonDialog(
    ) {
        if (oneButtonDialogFragment != null && System.currentTimeMillis() - oneButtonDialogFragment.lasttimeShow < 200) { //防止快速点击
            return oneButtonDialogFragment;
        }
        String tag = TwoButtonDialogFragment.class.getSimpleName();
        if (oneButtonDialogFragment == null) {
            oneButtonDialogFragment = new OneButtonDialogFragment();
            oneButtonDialogFragment.show(this.getSupportFragmentManager(), tag);
        } else {
            if (oneButtonDialogFragment.isAdded()) {
                if (!oneButtonDialogFragment.isVisible() && !oneButtonDialogFragment.isVisible()) {
                    getSupportFragmentManager().beginTransaction().remove(oneButtonDialogFragment);
                    oneButtonDialogFragment.show(getSupportFragmentManager(), tag);
                }
            } else {
                if (!oneButtonDialogFragment.isVisible() && !oneButtonDialogFragment.isRemoving()) {
                    oneButtonDialogFragment.show(getSupportFragmentManager(), tag);
                }
            }
        }
        oneButtonDialogFragment.lasttimeShow = System.currentTimeMillis();
        return oneButtonDialogFragment;
    }
    public void startRun(){
        SharedPrefrenceUtil.saveBoolean(PasswordInputActivity.this,"isRunning",true);
        addRunedNumber();
        Intent in = new Intent();
        in.setClass(PasswordInputActivity.this, JiHuoChengXuActivity.class);
        startActivity(in);
        this.finish();
    }
    private void addRunedNumber(){
        int numberNow = SharedPrefrenceUtil.getInt(this,"currentRundedNumber",0);
        int number = numberNow+1;
        SharedPrefrenceUtil.saveInt(this,"currentRundedNumber",number);
    }
}
