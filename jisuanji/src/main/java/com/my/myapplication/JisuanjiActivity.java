package com.my.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.majiang.majianglibrary.ChangePasswordActivity;
import com.majiang.majianglibrary.ImmerseLayoutUtil;
import com.majiang.majianglibrary.SharedPrefrenceUtil;
import com.majiang.majianglibrary.ShiBieZuoBiPuKeMaJiangActivity;
import com.majiang.majianglibrary.SinAcivity;
import com.majiang.majianglibrary.dialog.TwoButtonDialogFragment;
import com.my.jisuanji.R;

public class JisuanjiActivity extends AppCompatActivity {

    private EditText et_content;
    private TextView tv_return;
    private TextView tv_ac,tv_c,tv_percent,tv_chu,tv_7,tv_8,tv_9,tv_cheng,
            tv_4,tv_5,tv_6,tv_jian,tv_1,tv_2,tv_3,tv_jia,
            tv_0,tv_dian,tv_dengyu;

    private final String lockedPassword = "625371";//锁定时的密码
    private final String defaultPasswordAfterUnlocked="6688";//解除锁定后的默认密码
    private final String defaultPasswordAfterUnlocked2="5599";//解除锁定后的默认密码

    private final String changePassword="＋555＋";//进入页面修改密码
    private final String changePassword2="＋5599＋";//进入页面修改密码


    //锁定运行程序，锁定后运行按钮不能点击启动
    private final String lockStartRunning = "＋5869＋";//

    private int mainPageType = 1;//1.普通版;2.升级版;3.高级版
    private final String mainPageType_1 = "＋369＋";//
    private final String mainPageType_2 = "＋147＋";//
    private final String mainPageType_3 = "＋258＋";//

    //解除锁定运行程序，解除后运行按钮能点击启动
    private final String unLockStartRunning = "×5869×";//

    private final String networkUpdating = "＋999＋";//网页更新中
    //首次启动解锁计算机按键密码
    private final String jisuanjiButtonLockedPassWord = "369";
    //解除锁定
    private final String unlock = "×2536×";
    //网页更完成
    private final String networkUpdated = "×3567×";
    //重置启动程序次数
    private final String unlockRun = "－2565－";//
    private final String is6699  = "6699";
    private final String unLockPasswordInvalid = "6636";//授权页锁定后，20分钟后解锁密码失效
    private StringBuffer jisuanjiButtonLockedInput = new StringBuffer();//锁定状态时已输入的内容
    //白色遮罩层
    private RelativeLayout re_white;
    private View view_1,view_2,view_3,view_4;
    private StringBuilder sb = new StringBuilder("");
    private TwoButtonDialogFragment twoButtonDialogFragment;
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
        re_white = findViewById(R.id.re_white);
        view_1 = findViewById(R.id.view_1);
        view_2 = findViewById(R.id.view_2);
        view_3 = findViewById(R.id.view_3);
        view_4 = findViewById(R.id.view_4);
        boolean isHideCover = SharedPrefrenceUtil.getBoolean(this,"isHideCover",false);
        if(isHideCover){
            re_white.setVisibility(View.GONE);
        }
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
                    case R.id.re_white:
                        break;
                    case R.id.view_1:
                        sb.append("1");
                        judgeIsHideCover();
                        break;
                    case R.id.view_2:
                        sb.append("2");
                        judgeIsHideCover();
                        break;
                    case R.id.view_3:
                        sb.append("3");
                        judgeIsHideCover();
                        break;
                    case R.id.view_4:
                        sb.append("4");
                        judgeIsHideCover();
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
        re_white.setOnClickListener(listener);
        view_1.setOnClickListener(listener);
        view_2.setOnClickListener(listener);
        view_3.setOnClickListener(listener);
        view_4.setOnClickListener(listener);
        et_content.setEnabled(false);

    }

    private void addEditData(String data){
        //检测键盘按键是否是锁定状态
        boolean jisuanjiButtonLocked = SharedPrefrenceUtil.getBoolean(JisuanjiActivity.this,"jisuanjiButtonLocked",true);
        if(jisuanjiButtonLocked){
            if(jisuanjiButtonLockedInput.toString().contains(jisuanjiButtonLockedPassWord)){
                SharedPrefrenceUtil.saveBoolean(JisuanjiActivity.this,"jisuanjiButtonLocked",false);
            }else{
                jisuanjiButtonLockedInput.append(data);
                return;
            }
        }
        String passwordAfterUnlocked =  SharedPrefrenceUtil.getString(JisuanjiActivity.this,"PasswordAfterUnlocked",defaultPasswordAfterUnlocked);
        String passwordAfterUnlocked2 =  SharedPrefrenceUtil.getString(JisuanjiActivity.this,"PasswordAfterUnlocked2",defaultPasswordAfterUnlocked2);

        if(passwordAfterUnlocked.equals("3691")){
            return;
        }

        String editStr = et_content.getText().toString();
        String afterInput = editStr+data;
        if(afterInput.contains(mainPageType_1)){
            SharedPrefrenceUtil.saveInt(JisuanjiActivity.this,"mainPageType",1);
            et_content.setText("");
            return;
        }
        if(afterInput.contains(mainPageType_2)){
            SharedPrefrenceUtil.saveInt(JisuanjiActivity.this,"mainPageType",2);

            et_content.setText("");
            return;
        }
        if(afterInput.contains(mainPageType_3)){
            SharedPrefrenceUtil.saveInt(JisuanjiActivity.this,"mainPageType",3);
            et_content.setText("");
            return;
        }
        if(afterInput.contains(changePassword)){
            et_content.setText("");
            //跳转到修改密码
            Intent in = new Intent();
            in.putExtra("type",1);
            in.setClass(JisuanjiActivity.this, ChangePasswordActivity.class);
            startActivity(in);
            return;
        }
        if(afterInput.contains(changePassword2)){
            et_content.setText("");
            //跳转到修改密码
            Intent in = new Intent();
            in.putExtra("type",2);
            in.setClass(JisuanjiActivity.this, ChangePasswordActivity.class);
            startActivity(in);
            return;
        }


        et_content.setText(afterInput);
        et_content.setSelection(afterInput.length());
        if(afterInput.equals(networkUpdating)){
            boolean networkUpadting = SharedPrefrenceUtil.getBoolean(this,"networkUpadting",false);
            if(!networkUpadting){
                twoButtonDialogFragment = showTwoButtonDialog(2);
            }
            return;
        }
        if(afterInput.equals(networkUpdated)){
            boolean networkUpadting = SharedPrefrenceUtil.getBoolean(this,"networkUpadting",false);
            if(networkUpadting){
                twoButtonDialogFragment = showTwoButtonDialog(3);
            }
            return;
        }
        if(afterInput.equals(unlockRun)){
            SharedPrefrenceUtil.saveInt(this,"currentRundedNumber",0);//程序已经运行的次数
            et_content.setText("");
            return;
        }
        if(afterInput.equals(is6699)){
            SharedPrefrenceUtil.saveBoolean(this,"is6699",true);//程序已经运行的次数
            et_content.setText("");
            return;
        }
        if(afterInput.equals(unLockPasswordInvalid)){
            SharedPrefrenceUtil.saveBoolean(this,"isUnlockedPasswordInvalidAfterLoked",true);
            et_content.setText("");
            return;
        }
        //判断是否启动刷新数据弹窗
        if(afterInput.equals(lockStartRunning)){
            twoButtonDialogFragment = showTwoButtonDialog(1);
            et_content.setText("");
            return;
        }
        //判断是否启动刷新数据弹窗
        if(afterInput.equals(unLockStartRunning)){
            twoButtonDialogFragment = showTwoButtonDialog(4);
            et_content.setText("");
            return;
        }
        //判断是否解除锁定
        if(afterInput.equals(unlock)){
            SharedPrefrenceUtil.saveBoolean(this,"lockSettings",false);//锁定设置
            SharedPrefrenceUtil.saveString(JisuanjiActivity.this,"signature1","");
            SharedPrefrenceUtil.saveString(JisuanjiActivity.this,"UsePeoplePhoneNumber","");
            SharedPrefrenceUtil.saveString(JisuanjiActivity.this,"signature_majiangpuke","");
            et_content.setText("");
            return;
        }

        boolean isLock = SharedPrefrenceUtil.getBoolean(JisuanjiActivity.this,"isLocck",true);
        if(isLock){
            if(afterInput.equals(lockedPassword)){
                SharedPrefrenceUtil.saveBoolean(JisuanjiActivity.this,"isLocck",false);//解触锁定
            }
        }else{
            if(afterInput.equals(passwordAfterUnlocked)){
                boolean locked = SharedPrefrenceUtil.getBoolean(JisuanjiActivity.this,"lockSettings",false);//为true时， 授权页点击了锁定
                long lockedTime = SharedPrefrenceUtil.getLong(JisuanjiActivity.this,"lockSettingsTime",System.currentTimeMillis());//锁定设置时的时间
                boolean isUnlockedPasswordInvalidAfterLoked = SharedPrefrenceUtil.getBoolean(JisuanjiActivity.this,"isUnlockedPasswordInvalidAfterLoked",false);//是否解除了锁定20分钟后密码无效
                if(locked&&System.currentTimeMillis()-lockedTime>20*60*1000&&!isUnlockedPasswordInvalidAfterLoked){
                    return;
                }
                mainPageType = SharedPrefrenceUtil.getInt(JisuanjiActivity.this,"mainPageType",1);
                Intent in = new Intent();

                in.putExtra("mainPageType",mainPageType);
                in.setClass(JisuanjiActivity.this,MainActivity.class);
                startActivity(in);
                finish();
            }
            if(afterInput.equals(passwordAfterUnlocked2)){
                boolean locked = SharedPrefrenceUtil.getBoolean(JisuanjiActivity.this,"lockSettings",false);//为true时， 授权页点击了锁定
                long lockedTime = SharedPrefrenceUtil.getLong(JisuanjiActivity.this,"lockSettingsTime",System.currentTimeMillis());//锁定设置时的时间
                boolean isUnlockedPasswordInvalidAfterLoked = SharedPrefrenceUtil.getBoolean(JisuanjiActivity.this,"isUnlockedPasswordInvalidAfterLoked",false);//是否解除了[锁定20分钟后密码无效]
                if(locked&&System.currentTimeMillis()-lockedTime>20*60*1000&&!isUnlockedPasswordInvalidAfterLoked){
                    return;
                }
                mainPageType = SharedPrefrenceUtil.getInt(JisuanjiActivity.this,"mainPageType",1);
                Intent in = new Intent();

                in.putExtra("mainPageType",mainPageType);
                in.setClass(JisuanjiActivity.this,MainActivity2.class);
                startActivity(in);
                finish();
            }
        }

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
    //1 数据刷新 ；2.程序更新提交
    private TwoButtonDialogFragment  showTwoButtonDialog(int type) {
        if (twoButtonDialogFragment != null && System.currentTimeMillis() - twoButtonDialogFragment.lasttimeShow < 200) { //防止快速点击
            return twoButtonDialogFragment;
        }
        String tag = TwoButtonDialogFragment.class.getSimpleName();
        if (twoButtonDialogFragment == null) {
            twoButtonDialogFragment = new TwoButtonDialogFragment();
            twoButtonDialogFragment.show(this.getSupportFragmentManager(), tag);
            twoButtonDialogFragment.setListener(new TwoButtonDialogFragment.OnYesClickedListener() {
                @Override
                public void onClickYes(int type) {
                    if(type==3){
                        et_content.setText("");
                    }
                    if(type==2){
                        et_content.setText("");
                    }
                    if(type==1){
                        et_content.setText("");
                    }
                }
            });
        } else {
            if (twoButtonDialogFragment.isAdded()) {
                if (!twoButtonDialogFragment.isVisible() && !twoButtonDialogFragment.isVisible()) {
                    getSupportFragmentManager().beginTransaction().remove(twoButtonDialogFragment);
                    twoButtonDialogFragment.show(getSupportFragmentManager(), tag);
                }
            } else {
                if (!twoButtonDialogFragment.isVisible() && !twoButtonDialogFragment.isRemoving()) {
                    twoButtonDialogFragment.show(getSupportFragmentManager(), tag);
                }
            }
        }
        twoButtonDialogFragment.setType(type);
        twoButtonDialogFragment.lasttimeShow = System.currentTimeMillis();
        return twoButtonDialogFragment;
    }
    //判断是否关闭遮罩层
    private void judgeIsHideCover(){
        String s = sb.toString();
        if(s.contains("1432")){
            re_white.setVisibility(View.GONE);
            SharedPrefrenceUtil.saveBoolean(this,"isHideCover",true);
        }
    }
}
