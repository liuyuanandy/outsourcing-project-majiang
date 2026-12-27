package com.my.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.RelativeSizeSpan;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.majiang.majianglibrary.DaseSettingActivity;
import com.majiang.majianglibrary.ImmerseLayoutUtil;
import com.majiang.majianglibrary.JiHuoChengXuActivity;
import com.majiang.majianglibrary.JinDuXuanChuanActivity;
import com.majiang.majianglibrary.LocationSettingActivity;
import com.majiang.majianglibrary.PasswordInputActivity;
import com.majiang.majianglibrary.PlaySettingActivity;
import com.majiang.majianglibrary.QianshuJieMiActivity;
import com.majiang.majianglibrary.SharedPrefrenceUtil;
import com.majiang.majianglibrary.ShiBieZuoBiPuKeMaJiangActivity;
import com.majiang.majianglibrary.ShiZhanJiShuActivity;
import com.majiang.majianglibrary.ShouJiDeShiyongShuoMingActivity;
import com.majiang.majianglibrary.SinAcivity;
import com.majiang.majianglibrary.VideoPlayActivity;
import com.majiang.majianglibrary.XiuGaiWenBenNeiRongActivity;
import com.majiang.majianglibrary.dialog.NetWorkUpdateDialog;
import com.majiang.majianglibrary.scale.FrameLayoutUtil;
import com.majiang.majianglibrary.scale.Layout;
import com.majiang.majianglibrary.scale.ScreenUtil;
import com.majiang.majianglibrary.util.FlashlightHelper;
import com.my.jisuanji.R;

import java.util.ArrayList;

public class MainActivity2 extends AppCompatActivity {

    private LinearLayout root;
    private TextView tv_pindian_1,tv_pindian_2,tv_pindian_3,tv_pindian_4;
    private View v_pindian_1,v_pindian_2,v_pindian_3,v_pindian_4;

    private TextView tv_title;
    private View v_top_back;
    private ImageView iv_xi,iv_bei,iv_logo,iv_nan,iv_dong,v_shibie_puke,v_shibie_majiang,iv_use_describe;
    private ImageView iv_drag;
    private View v_jiancexiaoguo,v_line_1,v_line_2,v_line_3,v_line_4,v_line_5,v_line_6;
    private TextView tv_jiancexiaoguo_1,tv_jiancexiaoguo_2,tv_jiancexiaoguo_3,tv_jiancexiaoguo_4,tv_jiancexiaoguo_5,
            tv_jiancexiaoguo_hint,tv_jiancexiaoguo_hint_1,tv_jiancexiaoguo_hint_2,tv_jiancexiaoguo_hint_3,tv_jiancexiaoguo_hint_4,tv_use_describe;
    private View v_ivs_back;
    private ImageView iv_plays,iv_dase,iv_location_setting,iv_run_program,iv_sin,iv_red_dot_1,iv_red_dot_2,iv_red_dot_3;

    private ImageView v_hint_1,v_hint_2,v_qianshu_pojie,v_skill,v_jinduxuanchuan,v_zhuanyezixun;
    private TextView tv_hint_1,tv_hint_2,tv_qianshu_pojie,tv_skill,tv_jinduxuanchuan,tv_zhuanyezixun,tv_shibie_puke,tv_shibie_majiang;
    //检测
    private View v_jiance_back;
    private ImageView v_jiance_1,v_jiance_2;
    private TextView tv_jiance_1,tv_jiance_2;
    private TextView tv_home_hint;
    private ImageView iv_pindian_1,iv_pindian_2,iv_pindian_3,iv_pindian_4;
    private TextView tv_home_hint_left ,tv_home_hint_right;
    private ArrayList<View> scaleViews = new ArrayList<>();
    private ArrayList<View> scaleTextViews = new ArrayList<>();
    private FrameLayoutUtil frameLayoutUtil = new FrameLayoutUtil();
    private NetWorkUpdateDialog netWorkUpdateDialog;
    private boolean isHint1Selected,isHint2Selected;
    private boolean isButtonLocked = true;
    private StringBuilder kaixinyuleRecord = new StringBuilder();
    FlashlightHelper flashlightHelper;
    private int logoClickedNumber = 0;
    private int defaultBackGround = 1;
    private boolean isFlashlightTurnOn = false;

    private Handler handler = new Handler();

    private int resourceSin;
    private int resourceUnlockedPlay,resourceUnlockedDase,resourceUnlockedLocation,resourceUnlockedRun,resourceUnlockedRuning;
    private int resourceLockedPlay,resourceLockedDase,resourceLockedLocation,resourceLockedRun,resourceLockedRuning;


    @SuppressLint("ClickableViewAccessibility")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_2);
        root = findViewById(R.id.root);
        ImmerseLayoutUtil.setImmerseLayout(this,root);
        flashlightHelper = new FlashlightHelper(this);
        ScreenUtil.setLayoutNum(this);
        tv_title = findViewById(R.id.tv_title);
        v_top_back = findViewById(R.id.v_top_back);
        iv_xi = findViewById(R.id.iv_xi);
        iv_bei = findViewById(R.id.iv_bei);
        iv_logo = findViewById(R.id.iv_logo);
        iv_nan = findViewById(R.id.iv_nan);
        iv_dong = findViewById(R.id.iv_dong);
        v_shibie_puke = findViewById(R.id.v_shibie_puke);
        v_shibie_majiang = findViewById(R.id.v_shibie_majiang);
        iv_use_describe = findViewById(R.id.iv_use_describe);


        tv_pindian_1 = findViewById(R.id.tv_pindian_1);
        tv_pindian_2 = findViewById(R.id.tv_pindian_2);
        tv_pindian_3 = findViewById(R.id.tv_pindian_3);
        tv_pindian_4 = findViewById(R.id.tv_pindian_4);

        v_pindian_1 = findViewById(R.id.v_pindian_1);
        v_pindian_2 = findViewById(R.id.v_pindian_2);
        v_pindian_3 = findViewById(R.id.v_pindian_3);
        v_pindian_4 = findViewById(R.id.v_pindian_4);


        v_ivs_back = findViewById(R.id.v_ivs_back);
        iv_plays = findViewById(R.id.iv_plays);
        iv_dase = findViewById(R.id.iv_dase);
        iv_location_setting = findViewById(R.id.iv_location_setting);
        iv_run_program = findViewById(R.id.iv_run_program);
//        iv_sin= findViewById(R.id.iv_sin);

        v_hint_1 = findViewById(R.id.v_hint_1);
        v_hint_2 = findViewById(R.id.v_hint_2);
        iv_red_dot_1 = findViewById(R.id.iv_red_dot_1);
        iv_red_dot_2 = findViewById(R.id.iv_red_dot_2);
        iv_red_dot_3 = findViewById(R.id.iv_red_dot_3);

        v_qianshu_pojie = findViewById(R.id.v_qianshu_pojie);
        v_skill = findViewById(R.id.v_skill);
        v_jinduxuanchuan = findViewById(R.id.v_jinduxuanchuan);
        v_zhuanyezixun = findViewById(R.id.v_zhuanyezixun);

        tv_hint_1 = findViewById(R.id.tv_hint_1);
        tv_hint_2 = findViewById(R.id.tv_hint_2);
        tv_qianshu_pojie = findViewById(R.id.tv_qianshu_pojie);
        tv_skill = findViewById(R.id.tv_skill);
        tv_jinduxuanchuan = findViewById(R.id.tv_jinduxuanchuan);
        tv_zhuanyezixun = findViewById(R.id.tv_zhuanyezixun);
        tv_shibie_puke = findViewById(R.id.tv_shibie_puke);
        tv_shibie_majiang = findViewById(R.id.tv_shibie_majiang);

        iv_pindian_1 = findViewById(R.id.iv_pindian_1);
        iv_pindian_2 = findViewById(R.id.iv_pindian_2);
        iv_pindian_3 = findViewById(R.id.iv_pindian_3);
        iv_pindian_4 = findViewById(R.id.iv_pindian_4);
        iv_drag =findViewById(R.id.iv_drag);

        v_jiancexiaoguo = findViewById(R.id.v_jiancexiaoguo);
        v_line_1 = findViewById(R.id.v_line_1);
        v_line_2 = findViewById(R.id.v_line_2);
        v_line_3 = findViewById(R.id.v_line_3);
        v_line_4 = findViewById(R.id.v_line_4);
        v_line_5 = findViewById(R.id.v_line_5);
        v_line_6 = findViewById(R.id.v_line_6);
        tv_jiancexiaoguo_1 = findViewById(R.id.tv_jiancexiaoguo_1);
        tv_jiancexiaoguo_2 = findViewById(R.id.tv_jiancexiaoguo_2);
        tv_jiancexiaoguo_3 = findViewById(R.id.tv_jiancexiaoguo_3);
        tv_jiancexiaoguo_4 = findViewById(R.id.tv_jiancexiaoguo_4);
        tv_jiancexiaoguo_5 = findViewById(R.id.tv_jiancexiaoguo_5);


        tv_jiancexiaoguo_hint = findViewById(R.id.tv_jiancexiaoguo_hint);
        tv_jiancexiaoguo_hint_1 = findViewById(R.id.tv_jiancexiaoguo_hint_1);
        tv_jiancexiaoguo_hint_2 = findViewById(R.id.tv_jiancexiaoguo_hint_2);
        tv_jiancexiaoguo_hint_3 = findViewById(R.id.tv_jiancexiaoguo_hint_3);
        tv_jiancexiaoguo_hint_4 = findViewById(R.id.tv_jiancexiaoguo_hint_4);
        tv_home_hint = findViewById(R.id.tv_home_hint);
        tv_home_hint_left = findViewById(R.id.tv_home_hint_left);
        tv_home_hint_right = findViewById(R.id.tv_home_hint_right);


        //检测
        v_jiance_back = findViewById(R.id.v_jiance_back);
        v_jiance_1 = findViewById(R.id.v_jiance_1);
        v_jiance_2 = findViewById(R.id.v_jiance_2);
        tv_jiance_1 = findViewById(R.id.tv_jiance_1);
        tv_jiance_2 = findViewById(R.id.tv_jiance_2);

        tv_use_describe = findViewById(R.id.tv_use_describe);
        setScaleViews();
        int mainPageType = SharedPrefrenceUtil.getInt(MainActivity2.this,"mainPageType",1);
        mainPageType = 1;
        setUseMainPageType(mainPageType);

        View.OnClickListener listener = new View.OnClickListener() {
            @SuppressLint("NonConstantResourceId")
            @Override
            public void onClick(View v) {
                switch (v.getId()){
                    case R.id.v_pindian_1:
                        onclickSetPinDian(0);
                        break;
                    case R.id.v_pindian_2:
                        onclickSetPinDian(1);
                        break;
                    case R.id.v_pindian_3:
                        onclickSetPinDian(2);
                        break;
                    case R.id.v_pindian_4:
                        onclickSetPinDian(3);
                        break;
                    case R.id.iv_plays:

                        break;
                    case R.id.iv_dase:

                        break;
                    case R.id.iv_location_setting:

                        break;
                    case R.id.iv_run_program:

                        break;
                    case R.id.iv_sin:
                        break;
                    case R.id.v_qianshu_pojie:
                        jumpToActivity(QianshuJieMiActivity.class);

                        break;
                    case R.id.v_skill:
                        jumpToActivity(ShiZhanJiShuActivity.class);

                        break;
                    case R.id.v_jinduxuanchuan:
                        jumpToActivity(JinDuXuanChuanActivity.class);
                        break;
                    case R.id.v_zhuanyezixun:
                        Intent  zixun = new Intent();
                        zixun.setClass(MainActivity2.this, VideoPlayActivity.class);
                        zixun.putExtra("type",6);
                        startActivity(zixun);
                        break;
                    case R.id.v_shibie_puke:
                    case R.id.v_shibie_majiang:
                        jumpToActivity(ShiBieZuoBiPuKeMaJiangActivity.class);
                        break;
                    case R.id.tv_jiancexiaoguo_1:
                        startJiance(1);
                        break;
                    case R.id.tv_jiancexiaoguo_2:
                        startJiance(2);
                        break;
                    case R.id.tv_jiancexiaoguo_3:
                        startJiance(3);
                        break;
                    case R.id.tv_jiancexiaoguo_4:
                        startJiance(4);
                        break;
                    case R.id.tv_jiancexiaoguo_5:
                        startJiance(5);
                        break;
                    case R.id.tv_use_describe:
                        Intent  shoujishiyongshuomoing = new Intent();
                        shoujishiyongshuomoing.setClass(MainActivity2.this, ShouJiDeShiyongShuoMingActivity.class);
                        startActivity(shoujishiyongshuomoing);
                        break;
                    case R.id.v_hint_1:
                        if(isHint1Selected){
                            isHint1Selected=false;
                            v_hint_1.setImageDrawable(getResources().getDrawable(com.majiang.majianglibrary.R.mipmap.main_item_back_3_un));
                        }else{
                            if(!isHint2Selected){
                                isHint1Selected=true;
                                v_hint_1.setImageDrawable(getResources().getDrawable(com.majiang.majianglibrary.R.mipmap.main_item_back_3_selected));
                            }
                        }
                        SharedPrefrenceUtil.saveBoolean(MainActivity2.this,"isHint1Selected",isHint1Selected);
                        break;
                    case R.id.v_hint_2:
                        if(isHint2Selected){
                            isHint2Selected=false;
                            v_hint_2.setImageDrawable(getResources().getDrawable(com.majiang.majianglibrary.R.mipmap.main_item_back_3_un));
                        }else{
                            if(!isHint1Selected){
                                isHint2Selected=true;
                                v_hint_2.setImageDrawable(getResources().getDrawable(com.majiang.majianglibrary.R.mipmap.main_item_back_3_selected));
                            }
                        }
                        SharedPrefrenceUtil.saveBoolean(MainActivity2.this,"isHint2Selected",isHint2Selected);
                        break;
                    case R.id.v_jiance_1:
                        if(isFlashlightTurnOn){
                            isFlashlightTurnOn = false;
                        }else{
                            isFlashlightTurnOn = true;
                        }
                        if(isFlashlightTurnOn) {
                            tv_jiance_1.setText("检测功能开启");
                            tv_jiance_1.setTextColor(getResources().getColor(com.majiang.majianglibrary.R.color.color2ca50b));
                            flashlightHelper.turnOn();
                        }else{
                            tv_jiance_1.setText("检测作弊麻将");
                            tv_jiance_1.setTextColor(getResources().getColor(com.majiang.majianglibrary.R.color.color901935));
                            flashlightHelper.turnOff();
                        }
                        break;
                    case R.id.v_jiance_2:
                        Intent intent = new Intent();
                        intent.setAction("android.media.action.STILL_IMAGE_CAMERA");
                        startActivity(intent);
                        break;
                }
            }
        };

        v_pindian_1.setOnClickListener(listener);
        v_pindian_2.setOnClickListener(listener);
        v_pindian_3.setOnClickListener(listener);
        v_pindian_4.setOnClickListener(listener);

        iv_plays.setOnClickListener(listener);
        iv_dase.setOnClickListener(listener);
        iv_location_setting.setOnClickListener(listener);
        iv_run_program.setOnClickListener(listener);
//        iv_sin.setOnClickListener(listener);
        v_qianshu_pojie.setOnClickListener(listener);
        v_skill.setOnClickListener(listener);
        v_jinduxuanchuan.setOnClickListener(listener);
        v_zhuanyezixun.setOnClickListener(listener);
        v_shibie_puke.setOnClickListener(listener);
        v_shibie_majiang.setOnClickListener(listener);

        tv_jiancexiaoguo_1.setOnClickListener(listener);
        tv_jiancexiaoguo_2.setOnClickListener(listener);
        tv_jiancexiaoguo_3.setOnClickListener(listener);
        tv_jiancexiaoguo_4.setOnClickListener(listener);
        tv_jiancexiaoguo_5.setOnClickListener(listener);
        tv_use_describe.setOnClickListener(listener);

        v_jiance_1.setOnClickListener(listener);
        v_jiance_2.setOnClickListener(listener);

        //设置方位
        String locationTags = SharedPrefrenceUtil.getString(MainActivity2.this,"locationTags","");
        if(!locationTags.equals("")){
            iv_dong.setTag(locationTags.substring(0,1));
            setLocationImage(iv_dong,locationTags.substring(0,1));

            iv_nan.setTag(locationTags.substring(1,2));
            setLocationImage(iv_nan,locationTags.substring(1,2));

            iv_xi.setTag(locationTags.substring(2,3));
            setLocationImage(iv_xi,locationTags.substring(2,3));

            iv_bei.setTag(locationTags.substring(3,4));
            setLocationImage(iv_bei,locationTags.substring(3,4));

        }
    }
    private void setScaleViews(){
        scaleViews.add(v_top_back);
        scaleViews.add(iv_xi);
        scaleViews.add(iv_bei);
        scaleViews.add(iv_logo);
        scaleViews.add(iv_nan);
        scaleViews.add(iv_dong);
        scaleViews.add(v_shibie_puke);
        scaleViews.add(v_shibie_majiang);
        scaleViews.add(iv_use_describe);

        scaleViews.add(v_pindian_1);
        scaleViews.add(v_pindian_2);
        scaleViews.add(v_pindian_3);
        scaleViews.add(v_pindian_4);
        scaleViews.add(iv_pindian_1);
        scaleViews.add(iv_pindian_2);
        scaleViews.add(iv_pindian_3);
        scaleViews.add(iv_pindian_4);

        scaleViews.add(v_ivs_back);
        scaleViews.add(iv_plays);
        scaleViews.add(iv_dase);
        scaleViews.add(iv_location_setting);
        scaleViews.add(iv_run_program);
//        scaleViews.add(iv_sin);

        scaleViews.add(v_hint_1);
        scaleViews.add(v_hint_2);
        scaleViews.add(iv_red_dot_1);
        scaleViews.add(iv_red_dot_2);
        scaleViews.add(iv_red_dot_3);


        scaleViews.add(v_qianshu_pojie);
        scaleViews.add(v_skill);
        scaleViews.add(v_jinduxuanchuan);
        scaleViews.add(v_zhuanyezixun);

        scaleViews.add(v_jiancexiaoguo);
        scaleViews.add(v_line_1);
        scaleViews.add(v_line_2);
        scaleViews.add(v_line_3);
        scaleViews.add(v_line_4);
        scaleViews.add(v_line_5);
        scaleViews.add(v_line_6);

        scaleViews.add(v_jiance_back);
        scaleViews.add(v_jiance_1);
        scaleViews.add(v_jiance_2);


        scaleTextViews.add(tv_title);
        scaleTextViews.add(tv_pindian_1);
        scaleTextViews.add(tv_pindian_2);
        scaleTextViews.add(tv_pindian_3);
        scaleTextViews.add(tv_pindian_4);

        scaleTextViews.add(tv_hint_1);
        scaleTextViews.add(tv_hint_2);

        scaleTextViews.add(tv_qianshu_pojie);
        scaleTextViews.add(tv_skill);
        scaleTextViews.add(tv_jinduxuanchuan);
        scaleTextViews.add(tv_zhuanyezixun);
        scaleTextViews.add(tv_shibie_puke);
        scaleTextViews.add(tv_shibie_majiang);

        scaleTextViews.add(tv_jiancexiaoguo_1);
        scaleTextViews.add(tv_jiancexiaoguo_2);
        scaleTextViews.add(tv_jiancexiaoguo_3);
        scaleTextViews.add(tv_jiancexiaoguo_4);
        scaleTextViews.add(tv_jiancexiaoguo_5);

        scaleTextViews.add(tv_jiancexiaoguo_hint);
        scaleTextViews.add(tv_jiancexiaoguo_hint_1);
        scaleTextViews.add(tv_jiancexiaoguo_hint_2);
        scaleTextViews.add(tv_jiancexiaoguo_hint_3);
        scaleTextViews.add(tv_jiancexiaoguo_hint_4);

        scaleTextViews.add(tv_use_describe);
        scaleTextViews.add(tv_jiance_1);
        scaleTextViews.add(tv_jiance_2);
        scaleTextViews.add(tv_home_hint);
        scaleTextViews.add(tv_home_hint_left);
        scaleTextViews.add(tv_home_hint_right);
        frameLayoutUtil.scale(scaleViews, frameLayoutUtil.X_CENTER, frameLayoutUtil.Y_TOP);
        frameLayoutUtil.scale(scaleTextViews, frameLayoutUtil.X_CENTER, frameLayoutUtil.Y_TOP, frameLayoutUtil.TYPE_TEXT_VIEW);

    }
    private void setUseMainPageType(int mainPageType){
        setUseMainPageTopTitle(mainPageType);
        setUseMainPageMaJiangZhuoPan(mainPageType);
        setUseMainPageBackground(mainPageType);
        setUseMainPageButton(mainPageType);
    }
    private void setUseMainPageTopTitle(int mainPageType){
        String topTitle ="";
        switch (mainPageType){
            case 1:
                topTitle = getResources().getString(com.majiang.majianglibrary.R.string.top_title_1);
                break;
            default:
                topTitle = getResources().getString(com.majiang.majianglibrary.R.string.top_title_1);
        }
        switch (mainPageType){
            case 1:
                tv_title.setText(topTitle);

                break;
            default:
                tv_title.setText(topTitle);
                break;
        }
    }
    private void setUseMainPageMaJiangZhuoPan(int mainPageType){
        switch (mainPageType){
            case 1:
                iv_logo.setImageResource(com.majiang.majianglibrary.R.mipmap.ma_jiang_zhuo_pan_2);
                break;
            default:
                iv_logo.setImageResource(com.majiang.majianglibrary.R.mipmap.ma_jiang_zhuo_pan_2);

        }
    }
    private void setUseMainPageBackground(int mainPageType){
        switch (mainPageType){
            case 1:
                root.setBackgroundResource(com.majiang.majianglibrary.R.mipmap.default_background_003);
                break;
            default:
                root.setBackgroundResource(com.majiang.majianglibrary.R.mipmap.default_background_003);
                break;
        }
    }
    private void setUseMainPageButton(int mainPageType){
        switch (mainPageType){
            case 1:
                resourceUnlockedPlay = com.majiang.majianglibrary.R.drawable.selector_plays_premium;
                resourceUnlockedDase = com.majiang.majianglibrary.R.drawable.selector_dase_premium;
                resourceUnlockedLocation = com.majiang.majianglibrary.R.drawable.selector_location_setting_upgraded;
                resourceUnlockedRun = com.majiang.majianglibrary.R.drawable.selector_run_program_premium;
                resourceUnlockedRuning  = com.majiang.majianglibrary.R.drawable.selector_run_program_running;
                resourceSin = com.majiang.majianglibrary.R.drawable.selector_sin_premium;

                resourceLockedPlay = com.majiang.majianglibrary.R.mipmap.majiang_button_play_premium_locked;
                resourceLockedDase = com.majiang.majianglibrary.R.mipmap.majiang_button_dase_premium_locked;
                resourceLockedLocation = com.majiang.majianglibrary.R.mipmap.majiang_button_location_premium_locked;
                resourceLockedRun = com.majiang.majianglibrary.R.mipmap.majiang_button_run_premium_locked;
                resourceLockedRuning = com.majiang.majianglibrary.R.mipmap.majiang_button_running_premium;
                break;
        }
//        iv_sin.setImageResource(resourceSin);



    }

    private void jumpToActivity(Class<?> myclass){
//        SharedPrefrenceUtil.saveString(MainActivity.this,"signature","");
        Intent in  = new Intent();
        in.setClass(MainActivity2.this,myclass);
        startActivity(in);

    }
    private void jumpToJisuanjiActivity(){
        Intent in = new Intent();
        in.setClass(MainActivity2.this, JisuanjiActivity.class);
        in.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(in);
        finish();
    }
    private void jumpToChangeTextActivity(){
        Intent in  = new Intent();
        in.putExtra("changeLocation",1);
        String homeTitle = SharedPrefrenceUtil.getString(MainActivity2.this,"homeTitleContent","");
        if(homeTitle.equals("")){
            in.putExtra("originalText","麻将定制娱乐游戏");
        }else{
            in.putExtra("originalText",homeTitle);
        }
        in.setClass(MainActivity2.this, XiuGaiWenBenNeiRongActivity.class);
        startActivity(in);
    }

    private void onclickSetPinDian(int clickedPosition){
        boolean isLockSettingg= SharedPrefrenceUtil.getBoolean(MainActivity2.this,"lockSettings",false);
        boolean isRunning = SharedPrefrenceUtil.getBoolean(MainActivity2.this,"isRunning",false);
        if(isLockSettingg){
            if(!isRunning){
                return;
            }
        }
        int lastPindian = SharedPrefrenceUtil.getInt(MainActivity2.this,"pindianPosition",-1);
        if(clickedPosition==lastPindian){
            pindian(-1);
        }else{
            pindian(clickedPosition);
        }
    }
    private void pindian(int position){
        iv_pindian_1.setImageResource(com.majiang.majianglibrary.R.mipmap.pingdian01_unselected);
        iv_pindian_2.setImageResource(com.majiang.majianglibrary.R.mipmap.pingdian02_unselected);
        iv_pindian_3.setImageResource(com.majiang.majianglibrary.R.mipmap.pingdian03_unselected);
        iv_pindian_4.setImageResource(com.majiang.majianglibrary.R.mipmap.pingdian04_unselected);
        tv_pindian_1.setTextColor(getResources().getColor(com.majiang.majianglibrary.R.color.white));
        tv_pindian_2.setTextColor(getResources().getColor(com.majiang.majianglibrary.R.color.white));
        tv_pindian_3.setTextColor(getResources().getColor(com.majiang.majianglibrary.R.color.white));
        tv_pindian_4.setTextColor(getResources().getColor(com.majiang.majianglibrary.R.color.white));

        switch (position){
            case 0:
                tv_pindian_1.setTextColor(getResources().getColor(com.majiang.majianglibrary.R.color.selected2));
                iv_pindian_1.setImageResource(com.majiang.majianglibrary.R.mipmap.pingdian01_selected);
                break;
            case 1:
                tv_pindian_2.setTextColor(getResources().getColor(com.majiang.majianglibrary.R.color.selected2));
                iv_pindian_2.setImageResource(com.majiang.majianglibrary.R.mipmap.pingdian02_selected);
                break;
            case 2:
                tv_pindian_3.setTextColor(getResources().getColor(com.majiang.majianglibrary.R.color.selected2));
                iv_pindian_3.setImageResource(com.majiang.majianglibrary.R.mipmap.pingdian03_selected);
                break;
            case 3:
                tv_pindian_4.setTextColor(getResources().getColor(com.majiang.majianglibrary.R.color.selected2));
                iv_pindian_4.setImageResource(com.majiang.majianglibrary.R.mipmap.pingdian04_selected);
                break;
        }
        SharedPrefrenceUtil.saveInt(MainActivity2.this,"pindianPosition",position);

    }
    @Override
    public void onResume(){
        super.onResume();
        String homeTitle = SharedPrefrenceUtil.getString(MainActivity2.this,"homeTitleContent","");
        if(!homeTitle.equals("")){
            tv_title.setText(homeTitle);
        }
        boolean isRunning = SharedPrefrenceUtil.getBoolean(MainActivity2.this,"isRunning",false);
        //设置频点
        int pindianPosition = SharedPrefrenceUtil.getInt(MainActivity2.this,"pindianPosition",-1);
        pindian(pindianPosition);
        //设置是否锁定了设置
        boolean isLockSettingg= SharedPrefrenceUtil.getBoolean(MainActivity2.this,"lockSettings",false);
        if(isLockSettingg){//已锁定设置
            iv_plays.setImageDrawable(getResources().getDrawable(resourceLockedPlay));
            iv_dase.setImageDrawable(getResources().getDrawable(resourceLockedDase));
            iv_location_setting.setImageDrawable(getResources().getDrawable(resourceLockedLocation));
            iv_plays.setEnabled(false);
            iv_dase.setEnabled(false);
            iv_location_setting.setEnabled(false);
            if(isRunning){
                iv_run_program.setImageDrawable(getResources().getDrawable(resourceLockedRuning));
            }else{
                iv_run_program.setImageDrawable(getResources().getDrawable(resourceLockedRun));
            }
        }else{
            if(isButtonLocked){
                iv_plays.setImageDrawable(getResources().getDrawable(resourceLockedPlay));
                iv_dase.setImageDrawable(getResources().getDrawable(resourceLockedDase));
                iv_location_setting.setImageDrawable(getResources().getDrawable(resourceLockedLocation));
                if(isRunning){
                    iv_run_program.setImageDrawable(getResources().getDrawable(resourceLockedRuning));
                }else{
                    iv_run_program.setImageDrawable(getResources().getDrawable(resourceLockedRun));
                }
            }else{
                iv_plays.setImageDrawable(getResources().getDrawable(resourceUnlockedPlay));
                iv_dase.setImageDrawable(getResources().getDrawable(resourceUnlockedDase));
                iv_location_setting.setImageDrawable(getResources().getDrawable(resourceUnlockedLocation));
                if(isRunning){
                    iv_run_program.setImageDrawable(getResources().getDrawable(resourceUnlockedRuning));
                }else{
                    iv_run_program.setImageDrawable(getResources().getDrawable(resourceUnlockedRun));
                }
            }
        }
        resetLocation();
        //获取并设置交揭秘咨询费和送防作弊手机状态
        isHint1Selected = SharedPrefrenceUtil.getBoolean(this,"isHint1Selected",false);
        isHint2Selected = SharedPrefrenceUtil.getBoolean(this,"isHint2Selected",false);
        if(isHint1Selected){
            isHint1Selected=true;
            v_hint_1.setImageDrawable(getResources().getDrawable(com.majiang.majianglibrary.R.mipmap.main_item_back_3_selected));
        }
        if(isHint2Selected){
            isHint2Selected=true;
            v_hint_2.setImageDrawable(getResources().getDrawable(com.majiang.majianglibrary.R.mipmap.main_item_back_3_selected));
        }
    }
    private NetWorkUpdateDialog showOneButtonDialog(
    ) {
        if (netWorkUpdateDialog != null && System.currentTimeMillis() - netWorkUpdateDialog.lasttimeShow < 200) { //防止快速点击
            return netWorkUpdateDialog;
        }
        String tag = NetWorkUpdateDialog.class.getSimpleName();
        if (netWorkUpdateDialog == null) {
            netWorkUpdateDialog = new NetWorkUpdateDialog();
            netWorkUpdateDialog.show(this.getSupportFragmentManager(), tag);
        } else {
            if (netWorkUpdateDialog.isAdded()) {
                if (!netWorkUpdateDialog.isVisible() && !netWorkUpdateDialog.isVisible()) {
                    getSupportFragmentManager().beginTransaction().remove(netWorkUpdateDialog);
                    netWorkUpdateDialog.show(getSupportFragmentManager(), tag);
                }
            } else {
                if (!netWorkUpdateDialog.isVisible() && !netWorkUpdateDialog.isRemoving()) {
                    netWorkUpdateDialog.show(getSupportFragmentManager(), tag);
                }
            }
        }
        netWorkUpdateDialog.lasttimeShow = System.currentTimeMillis();
        return netWorkUpdateDialog;
    }
    private void startJiance(int type){
        Intent in = new Intent(this, VideoPlayActivity.class);
        in.putExtra("type",type);
        startActivity(in);
    }
    private void setLocationImage(ImageView ivLocation,String tag){
        switch (tag){
            case "东":
                ivLocation.setImageResource(com.majiang.majianglibrary.R.mipmap.icon_fangwei_1);
                break;
            case "南":
                ivLocation.setImageResource(com.majiang.majianglibrary.R.mipmap.icon_fangwei_2);
                break;
            case "西":
                ivLocation.setImageResource(com.majiang.majianglibrary.R.mipmap.icon_fangwei_3);
                break;
            case "北":
                ivLocation.setImageResource(com.majiang.majianglibrary.R.mipmap.icon_fangwei_4);
                break;
        }
    }

    //方位复位
    private void resetLocation(){
        iv_dong.setTag("东");
        iv_nan.setTag("南");
        iv_xi.setTag("西");
        iv_bei.setTag("北");
        setLocationImage(iv_dong,"东");
        setLocationImage(iv_nan,"南");
        setLocationImage(iv_xi,"西");
        setLocationImage(iv_bei,"北");
    }
    private void generateKinXinYuLeRecord(String key){
        kaixinyuleRecord.append(key);
        Log.e("--------->",kaixinyuleRecord.toString());
    }
    private void addRunedNumber(){
        int numberNow = SharedPrefrenceUtil.getInt(this,"currentRundedNumber",0);
        int number = numberNow+1;
        SharedPrefrenceUtil.saveInt(this,"currentRundedNumber",number);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }
}