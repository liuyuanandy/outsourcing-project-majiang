package com.my.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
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
import com.majiang.majianglibrary.JiShuZiXunActivity;
import com.majiang.majianglibrary.JinDuXuanChuanActivity;
import com.majiang.majianglibrary.LocationSettingActivity;
import com.majiang.majianglibrary.MianFieiShengjiActivity;
import com.majiang.majianglibrary.PasswordInputActivity;
import com.majiang.majianglibrary.PlaySettingActivity;
import com.majiang.majianglibrary.QianshuJieMiActivity;
import com.majiang.majianglibrary.SelectPlayNumberActivity;
import com.majiang.majianglibrary.SetTypeActivity;
import com.majiang.majianglibrary.SharedPrefrenceUtil;
import com.majiang.majianglibrary.ShiBieZuoBiPuKeMaJiangActivity;
import com.majiang.majianglibrary.ShiYongXuZhiActivity;
import com.majiang.majianglibrary.ShiZhanJiShuActivity;
import com.majiang.majianglibrary.ShouJiDeShiyongShuoMingActivity;
import com.majiang.majianglibrary.SinAcivity;
import com.majiang.majianglibrary.VideoPlayActivity;
import com.majiang.majianglibrary.XiuGaiWenBenNeiRongActivity;
import com.majiang.majianglibrary.dialog.NetWorkUpdateDialog;
import com.majiang.majianglibrary.scale.FrameLayoutUtil;
import com.majiang.majianglibrary.scale.Layout;
import com.majiang.majianglibrary.scale.ScreenUtil;
import com.my.jisuanji.R;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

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

    private ImageView iv_pindian_1,iv_pindian_2,iv_pindian_3,iv_pindian_4;
    private ArrayList<View> scaleViews = new ArrayList<>();
    private ArrayList<View> scaleTextViews = new ArrayList<>();
    private FrameLayoutUtil frameLayoutUtil = new FrameLayoutUtil();
    private NetWorkUpdateDialog netWorkUpdateDialog;
    private boolean isHint1Selected,isHint2Selected;
    private boolean isShowKinXinYuLe = true;
    private StringBuilder kaixinyuleRecord = new StringBuilder();
    private int logoClickedNumber = 0;
    private String changedTitle;

    @SuppressLint("ClickableViewAccessibility")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        View root = findViewById(R.id.root);
        ImmerseLayoutUtil.setImmerseLayout(this,root);
        changedTitle = this.getIntent().getStringExtra("changeTitle");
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
        iv_sin= findViewById(R.id.iv_sin);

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

        tv_use_describe = findViewById(R.id.tv_use_describe);
        setScaleViews();
        setTitle();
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
                            if(isShowKinXinYuLe){
                                generateKinXinYuLeRecord("开");
                            }else{
                                jumpToActivity(PlaySettingActivity.class);
                            }
                        break;
                    case R.id.iv_dase:
                        if(isShowKinXinYuLe){
                            generateKinXinYuLeRecord("心");
                        }else{
                            jumpToActivity(DaseSettingActivity.class);
                        }
                        break;
                    case R.id.iv_location_setting:
                        if(isShowKinXinYuLe){
                            generateKinXinYuLeRecord("娱");
                        }else{
                            jumpToActivity(LocationSettingActivity.class);
                        }
                        break;
                    case R.id.iv_run_program:
                        boolean isLockSetting= SharedPrefrenceUtil.getBoolean(MainActivity.this,"lockSettings",false);
                        boolean isRunning = SharedPrefrenceUtil.getBoolean(MainActivity.this,"isRunning",false);
                        int numberNow = SharedPrefrenceUtil.getInt(MainActivity.this,"currentRundedNumber",0);
                        if(numberNow>=90&&!isRunning){
                            return;
                        }

                        if(!isLockSetting&&isShowKinXinYuLe){
                            return;
                        }
                        boolean refreshedData=SharedPrefrenceUtil.getBoolean(MainActivity.this,"lockStartRunning",false);
                        if(refreshedData){
                            return;
                        }

                        if(!isRunning){
                            boolean networkUpadting =SharedPrefrenceUtil.getBoolean(MainActivity.this,"networkUpadting",false);
                            if(networkUpadting){
                                netWorkUpdateDialog = showOneButtonDialog();
                                return;
                            }
                        }

                        if(isLockSetting){
                            if(isRunning){
                                SharedPrefrenceUtil.saveBoolean(MainActivity.this,"isRunning",false);
                                iv_run_program.setImageDrawable(getResources().getDrawable(com.majiang.majianglibrary.R.mipmap.icon_home_le_un));
                                resetLocation();
                            }else{

                                SharedPrefrenceUtil.saveBoolean(MainActivity.this,"isRunning",true);
                                addRunedNumber();
                                iv_run_program.setImageDrawable(getResources().getDrawable(com.majiang.majianglibrary.R.mipmap.icon_home_le_run));
                            }
                        }else{
                            if(isRunning){
                                jumpToActivity(JiHuoChengXuActivity.class);
                            }else{
                                jumpToActivity(PasswordInputActivity.class);
                            }
                        }

                        break;
                    case R.id.iv_sin:
                        jumpToActivity(SinAcivity.class);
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
                        zixun.setClass(MainActivity.this, VideoPlayActivity.class);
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
                        shoujishiyongshuomoing.setClass(MainActivity.this, ShouJiDeShiyongShuoMingActivity.class);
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
                        SharedPrefrenceUtil.saveBoolean(MainActivity.this,"isHint1Selected",isHint1Selected);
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
                        SharedPrefrenceUtil.saveBoolean(MainActivity.this,"isHint2Selected",isHint2Selected);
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
        iv_sin.setOnClickListener(listener);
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
        v_hint_1.setOnClickListener(listener);
        v_hint_2.setOnClickListener(listener);

        iv_logo.setOnTouchListener(new View.OnTouchListener() {
            private long touchDownTime=0;
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()){
                    case MotionEvent.ACTION_DOWN:
                        touchDownTime = System.currentTimeMillis();
                        break;
                    case MotionEvent.ACTION_UP:
                        long clickLong = System.currentTimeMillis()-touchDownTime;
                        if(clickLong>10*1000){
                            jumpToChangeTextActivity();
                        }else if(clickLong<500){//控制解锁
                            if(kaixinyuleRecord.toString().contains("心开娱")){
                                logoClickedNumber = logoClickedNumber+1;
                                if(logoClickedNumber==3){
                                    kaixinyuleRecord.setLength(0);
                                    logoClickedNumber = 0;
                                    isShowKinXinYuLe = false;
                                    iv_plays.setImageDrawable(getResources().getDrawable(com.majiang.majianglibrary.R.drawable.selector_plays));
                                    iv_dase.setImageDrawable(getResources().getDrawable(com.majiang.majianglibrary.R.drawable.selector_dase));
                                    iv_location_setting.setImageDrawable(getResources().getDrawable(com.majiang.majianglibrary.R.drawable.selector_location_setting));
                                    boolean isRunning = SharedPrefrenceUtil.getBoolean(MainActivity.this,"isRunning",false);
                                    if(isRunning){
                                        iv_run_program.setImageDrawable(getResources().getDrawable(com.majiang.majianglibrary.R.drawable.selector_run_program_houtai));
                                    }else{
                                        iv_run_program.setImageDrawable(getResources().getDrawable(com.majiang.majianglibrary.R.drawable.selector_run_program));
                                    }
                                }
                            }
                        }
                        break;
                }
                return true;
            }
        });
        View.OnTouchListener onTouchListener = new View.OnTouchListener() {
            private int moveX;
            private int moveY;
            private int layoutX,layoutY;

            @SuppressLint("NonConstantResourceId")
            @Override
            public boolean onTouch(View v, MotionEvent ev) {
                boolean isRunning = SharedPrefrenceUtil.getBoolean(MainActivity.this,"isRunning",false);
                if(!isRunning){
                    return false;
                }
                //被按下时记录按下的坐标
                if(ev.getAction() == MotionEvent.ACTION_DOWN) {
                    //获取触摸点相对于父布局的坐标
                    moveX= (int)ev.getRawX();
                    moveY = (int)ev.getRawY();
                    Log.e("----------------->","ACTION_DOWN moveX="+moveX+";moveY="+moveY);
                    FrameLayout.LayoutParams v_p = (FrameLayout.LayoutParams)v.getLayoutParams();
                    layoutX = v_p.leftMargin-Layout.getScale(108-90)/2;
                    layoutY = v_p.topMargin-Layout.getScale(125-104)/2;
                    FrameLayout.LayoutParams p = (FrameLayout.LayoutParams)iv_drag.getLayoutParams();
                    p.width = Layout.getScale(108);
                    p.height = Layout.getScale(125);
                    p.leftMargin  = layoutX;
                    p.topMargin= layoutY;
                    iv_drag.setLayoutParams(p);
                    iv_drag.setVisibility(View.VISIBLE);
                    v.setVisibility(View.INVISIBLE);
                    String tag = (String)v.getTag();
                    setLocationImage(iv_drag,tag);
                }
                //dragImageView处于被拖动时，更新dragImageView位置
                else if((ev.getAction() == MotionEvent.ACTION_MOVE)) {
                    //设置触摸点为dragImageView中心
                    int offsetX = (int) (ev.getRawX()-moveX);
                    int offsetY = (int) (ev.getRawY()-moveY);
                    moveX = (int) ev.getRawX();
                    moveY = (int) ev.getRawY();
                    FrameLayout.LayoutParams p = (FrameLayout.LayoutParams)iv_drag.getLayoutParams();
                    if(offsetX + iv_drag.getX()+iv_drag.getHeight()>Layout.getScale(720)){
                        p.leftMargin = Layout.getScale(720)-iv_drag.getHeight();
                    }else if(offsetX + iv_drag.getX()<0){
                        p.leftMargin = 0;
                    }else{
                        p.leftMargin = (int) (offsetX + iv_drag.getX());
                    }
                    if(offsetY + iv_drag.getY()+iv_drag.getHeight()>Layout.getScale(470)){
                        p.topMargin = Layout.getScale(470)-iv_drag.getHeight();
                    }else if(offsetY + iv_drag.getY()<0){
                        p.topMargin = 0;
                    }else{
                        p.topMargin = (int) (offsetY + iv_drag.getY());
                    }
                    iv_drag.setLayoutParams(p);
                }
                //释放dragImageView
                else if((ev.getAction() == MotionEvent.ACTION_UP)||ev.getAction()==MotionEvent.ACTION_CANCEL) {
                    //判断拖动到的位置
                    FrameLayout.LayoutParams p_drag = (FrameLayout.LayoutParams)iv_drag.getLayoutParams();
                    int drag_center_x = p_drag.leftMargin+Layout.getScale(108)/2;
                    int drag_center_y = p_drag.topMargin+Layout.getScale(125)/2;

                    ImageView iv=null;
                    String str2 = null;
                    //东
                    FrameLayout.LayoutParams p_dong = (FrameLayout.LayoutParams)iv_dong.getLayoutParams();
                    if(drag_center_x>p_dong.leftMargin&&drag_center_x<p_dong.leftMargin+p_dong.width&&
                            drag_center_y>p_dong.topMargin&&drag_center_y<p_dong.topMargin+p_dong.height){
                        if(v!=iv_dong){
                            iv = iv_dong;
                        }
                    }
                    FrameLayout.LayoutParams p_nan = (FrameLayout.LayoutParams)iv_nan.getLayoutParams();

                    if(drag_center_x>p_nan.leftMargin&&drag_center_x<p_nan.leftMargin+p_nan.width&&
                            drag_center_y>p_nan.topMargin&&drag_center_y<p_nan.topMargin+p_nan.height){
                        if(v!=iv_nan){
                            iv = iv_nan;
                        }
                    }
                    FrameLayout.LayoutParams p_xi = (FrameLayout.LayoutParams)iv_xi.getLayoutParams();

                    if(drag_center_x>p_xi.leftMargin&&drag_center_x<p_xi.leftMargin+p_xi.width&&
                            drag_center_y>p_xi.topMargin&&drag_center_y<p_xi.topMargin+p_xi.height){
                        if(v!=iv_xi){
                            iv = iv_xi;
                        }
                    }
                    FrameLayout.LayoutParams p_bei = (FrameLayout.LayoutParams)iv_bei.getLayoutParams();
                    if(drag_center_x>p_bei.leftMargin&&drag_center_x<p_bei.leftMargin+p_bei.width&&
                            drag_center_y>p_bei.topMargin&&drag_center_y<p_bei.topMargin+p_bei.height){
                        if(v!=iv_bei){
                            iv = iv_bei;
                        }
                    }
                    if(iv!=null){
                        String str1 = (String)v.getTag();
                        str2 = (String)iv.getTag();
                        v.setTag(str2);
                        iv.setTag(str1);
                        setLocationImage(iv,str1);
                        setLocationImage((ImageView)v,str2);
                    }
                    iv_drag.setVisibility(View.INVISIBLE);
                    SharedPrefrenceUtil.saveString(MainActivity.this,"locationTags",(String)iv_dong.getTag()+iv_nan.getTag()+iv_xi.getTag()+iv_bei.getTag());
                   v.setVisibility(View.VISIBLE);
                }
                return true;
            }
        };
        iv_dong.setOnTouchListener(onTouchListener);
        iv_nan.setOnTouchListener(onTouchListener);
        iv_xi.setOnTouchListener(onTouchListener);
        iv_bei.setOnTouchListener(onTouchListener);

        //设置方位
        String locationTags = SharedPrefrenceUtil.getString(MainActivity.this,"locationTags","");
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
        scaleViews.add(iv_sin);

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

        frameLayoutUtil.scale(scaleViews, frameLayoutUtil.X_CENTER, frameLayoutUtil.Y_TOP);
        frameLayoutUtil.scale(scaleTextViews, frameLayoutUtil.X_CENTER, frameLayoutUtil.Y_TOP, frameLayoutUtil.TYPE_TEXT_VIEW);

    }
    private void setTitle(){
        String homeTitle = SharedPrefrenceUtil.getString(MainActivity.this,"homeTitleContent","");
        if(!homeTitle.equals("")){
            tv_title.setText(homeTitle);
        }else{
            if(changedTitle!=null&& !changedTitle.isEmpty()){
                tv_title.setText(changedTitle);
                tv_title.setTextColor(Color.parseColor("#FFFFFF"));
                if(changedTitle.equals(getResources().getString(com.majiang.majianglibrary.R.string.changeTitle1))){
                    tv_title.setBackgroundColor(getResources().getColor(com.majiang.majianglibrary.R.color.color1fc758));
                }
                if(changedTitle.equals(getResources().getString(com.majiang.majianglibrary.R.string.changeTitle2))){
                    tv_title.setBackgroundColor(getResources().getColor(com.majiang.majianglibrary.R.color.color26b6e8));
                }
            }
        }
    }
    private void jumpToActivity(Class<?> myclass){
//        SharedPrefrenceUtil.saveString(MainActivity.this,"signature","");
        Intent in  = new Intent();
        in.setClass(MainActivity.this,myclass);
        startActivity(in);

    }
    private void jumpToChangeTextActivity(){
        Intent in  = new Intent();
        in.putExtra("changeLocation",1);
        String homeTitle = SharedPrefrenceUtil.getString(MainActivity.this,"homeTitleContent","");
        if(homeTitle.equals("")){
            in.putExtra("originalText","麻将定制娱乐游戏");
        }else{
            in.putExtra("originalText",homeTitle);
        }
        in.setClass(MainActivity.this, XiuGaiWenBenNeiRongActivity.class);
        startActivity(in);
    }

    private void onclickSetPinDian(int clickedPosition){
        boolean isLockSettingg= SharedPrefrenceUtil.getBoolean(MainActivity.this,"lockSettings",false);
        boolean isRunning = SharedPrefrenceUtil.getBoolean(MainActivity.this,"isRunning",false);
        if(isLockSettingg){
            if(!isRunning){
                return;
            }
        }
        int lastPindian = SharedPrefrenceUtil.getInt(MainActivity.this,"pindianPosition",-1);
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
        SharedPrefrenceUtil.saveInt(MainActivity.this,"pindianPosition",position);

    }
    @Override
    public void onResume(){
        super.onResume();
        setTitle();
        boolean isRunning = SharedPrefrenceUtil.getBoolean(MainActivity.this,"isRunning",false);
        //设置频点
        int pindianPosition = SharedPrefrenceUtil.getInt(MainActivity.this,"pindianPosition",-1);
        pindian(pindianPosition);
        //设置是否锁定了设置
        boolean isLockSettingg= SharedPrefrenceUtil.getBoolean(MainActivity.this,"lockSettings",false);
        if(isLockSettingg){//已锁定设置
            iv_plays.setImageDrawable(getResources().getDrawable(com.majiang.majianglibrary.R.mipmap.icon_home_kai));
            iv_dase.setImageDrawable(getResources().getDrawable(com.majiang.majianglibrary.R.mipmap.icon_home_xin));
            iv_location_setting.setImageDrawable(getResources().getDrawable(com.majiang.majianglibrary.R.mipmap.icon_home_yu));
            iv_plays.setEnabled(false);
            iv_dase.setEnabled(false);
            iv_location_setting.setEnabled(false);
            if(isRunning){
                iv_run_program.setImageDrawable(getResources().getDrawable(com.majiang.majianglibrary.R.mipmap.icon_home_le_run));
            }else{
                iv_run_program.setImageDrawable(getResources().getDrawable(com.majiang.majianglibrary.R.mipmap.icon_home_le_un));
            }
        }else{
            if(isShowKinXinYuLe){
                iv_plays.setImageDrawable(getResources().getDrawable(com.majiang.majianglibrary.R.mipmap.icon_home_kai));
                iv_dase.setImageDrawable(getResources().getDrawable(com.majiang.majianglibrary.R.mipmap.icon_home_xin));
                iv_location_setting.setImageDrawable(getResources().getDrawable(com.majiang.majianglibrary.R.mipmap.icon_home_yu));
                if(isRunning){
                    iv_run_program.setImageDrawable(getResources().getDrawable(com.majiang.majianglibrary.R.mipmap.icon_home_le_run));
                }else{
                    iv_run_program.setImageDrawable(getResources().getDrawable(com.majiang.majianglibrary.R.mipmap.icon_home_le_un));
                }
            }else{
                iv_plays.setImageDrawable(getResources().getDrawable(com.majiang.majianglibrary.R.drawable.selector_plays));
                iv_dase.setImageDrawable(getResources().getDrawable(com.majiang.majianglibrary.R.drawable.selector_dase));
                iv_location_setting.setImageDrawable(getResources().getDrawable(com.majiang.majianglibrary.R.drawable.selector_location_setting));
                if(isRunning){
                    iv_run_program.setImageDrawable(getResources().getDrawable(com.majiang.majianglibrary.R.drawable.selector_run_program_houtai));
                }else{
                    iv_run_program.setImageDrawable(getResources().getDrawable(com.majiang.majianglibrary.R.drawable.selector_run_program));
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
}