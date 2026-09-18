package com.example.wenzibianji;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;

import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;

import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.majiang.majianglibrary.GlideUtil;
import com.majiang.majianglibrary.ImmerseLayoutUtil;

import com.majiang.majianglibrary.SharedPrefrenceUtil;

import com.majiang.majianglibrary.XiuGaiWenBenNeiRongActivity;
import com.majiang.majianglibrary.scale.FrameLayoutUtil;
import com.majiang.majianglibrary.scale.ScreenUtil;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private TextView tv_title;
    private View v_top_back;
    private ImageView iv_logo;
    private ImageView iv_xi,iv_dong,iv_nan,iv_bei;
    //
    private ImageView iv_play_1,iv_play_2,iv_play_3,iv_card_num;
    private TextView tv_play_1,tv_play_2,tv_play_3,tv_card_num;
    //
    private View v_options_back,v_options_vertical;
    private TextView tv_hint_2,tv_running_hint_1,tv_running_hint_2;
    private TextView tv_auto_location,tv_start_running,tv_stop_running;
    private ImageView iv_running,iv_auto_location_dot;
    //
    private View v_bottom_back;
    private TextView tv_hint,tv_return;

    private boolean isAutoLocation;
    private boolean isPlayOneOpen;
    private boolean isPlayThreeOpen;
    private boolean isPlayTwoOpen;
    private boolean isRunning;
    private int fangwei = -1;
    private PlayWay playWay;
    private int selectedPlay;

    private FrameLayoutUtil frameLayoutUtil = new FrameLayoutUtil();
    private ArrayList<View> scaleTextViews = new ArrayList();
    private ArrayList<View> scaleViews = new ArrayList();

    @SuppressLint("ClickableViewAccessibility")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        View root = findViewById(R.id.root);
        ImmerseLayoutUtil.setImmerseLayout(this, root);
        ScreenUtil.setLayoutNum(this);
        getAllViews();

        setScaleViews();
        setParams();

        String homeTitle = SharedPrefrenceUtil.getString(MainActivity.this, "homeTitleContent", "");
        if (!homeTitle.equals("")) {
            tv_title.setText(homeTitle);
        }
        setListener();
        setShouDongLocation(-1);
        isRuningJudge();
    }


    private void getAllViews(){
        tv_title = findViewById(R.id.tv_title);
        v_top_back = findViewById(R.id.v_top_back);

        iv_logo = findViewById(R.id.iv_logo);
        iv_xi = findViewById(R.id.iv_xi);
        iv_dong = findViewById(R.id.iv_dong);
        iv_nan = findViewById(R.id.iv_nan);
        iv_bei = findViewById(R.id.iv_bei);

        iv_play_1 = findViewById(R.id.iv_play_1);
        iv_play_2 = findViewById(R.id.iv_play_2);
        iv_play_3 = findViewById(R.id.iv_play_3);
        iv_card_num = findViewById(R.id.iv_card_num);
        tv_play_1 = findViewById(R.id.tv_play_1);
        tv_play_2 = findViewById(R.id.tv_play_2);
        tv_play_3 = findViewById(R.id.tv_play_3);
        tv_card_num = findViewById(R.id.tv_card_num);

        v_options_back = findViewById(R.id.v_options_back);
        v_options_vertical = findViewById(R.id.v_options_vertical);
        iv_running = findViewById(R.id.iv_running);
        tv_hint_2 = findViewById(R.id.tv_hint_2);
        tv_running_hint_1 = findViewById(R.id.tv_running_hint_1);
        tv_running_hint_2 = findViewById(R.id.tv_running_hint_2);
        tv_auto_location = findViewById(R.id.tv_auto_location);
        tv_start_running = findViewById(R.id.tv_start_running);
        tv_stop_running = findViewById(R.id.tv_stop_running);
        iv_auto_location_dot = findViewById(R.id.iv_auto_location_dot);


        v_bottom_back = findViewById(R.id.v_bottom_back);
        tv_hint = findViewById(R.id.tv_hint);
        tv_return = findViewById(R.id.tv_return);
    }
    private void setScaleViews(){
        scaleViews.add(v_top_back);
        scaleViews.add(iv_logo);
        scaleViews.add(iv_xi);
        scaleViews.add(iv_bei);
        scaleViews.add(iv_nan);
        scaleViews.add(iv_dong);
        scaleViews.add(iv_play_1);
        scaleViews.add(iv_play_2);
        scaleViews.add(iv_play_3);

        scaleViews.add(iv_card_num);
        scaleViews.add(v_options_back);
        scaleViews.add(v_options_vertical);
        scaleViews.add(iv_running);
        scaleViews.add(iv_auto_location_dot);
        scaleViews.add(v_bottom_back);

        scaleTextViews.add(tv_title);
        scaleTextViews.add(tv_play_1);
        scaleTextViews.add(tv_play_2);
        scaleTextViews.add(tv_play_3);
        scaleTextViews.add(tv_card_num);

        scaleTextViews.add(tv_hint_2);
        scaleTextViews.add(tv_running_hint_1);
        scaleTextViews.add(tv_running_hint_2);
        scaleTextViews.add(tv_auto_location);
        scaleTextViews.add(tv_start_running);
        scaleTextViews.add(tv_stop_running);

        scaleTextViews.add(tv_hint);
        scaleTextViews.add(tv_return);

        frameLayoutUtil.scale(scaleViews, frameLayoutUtil.X_CENTER, frameLayoutUtil.Y_TOP);
        frameLayoutUtil.scale(scaleTextViews, frameLayoutUtil.X_CENTER, frameLayoutUtil.Y_TOP, frameLayoutUtil.TYPE_TEXT_VIEW);

    }
    @SuppressLint("ClickableViewAccessibility")
    private void setListener(){
        View.OnClickListener listener = new View.OnClickListener() {
            @SuppressLint("NonConstantResourceId")
            @Override
            public void onClick(View v) {
                switch (v.getId()) {
                    case R.id.iv_play_1:
                        if (MainActivity.this.isRunning)
                            return;
                        MainActivity.this.setPlay1();
                        return;
                    case R.id.iv_play_2:
                        if (MainActivity.this.isRunning)
                            return;
                        MainActivity.this.setPlay2();
                        return;
                    case R.id.iv_play_3:
                        if (MainActivity.this.isRunning)
                            return;
                        MainActivity.this.setPlay3();
                        return;
                    case R.id.iv_card_num:
                        if (MainActivity.this.isRunning)
                            return;
                        MainActivity.this.jumpToActivity(SelectPlayNumberActivity.class);
                        break;
                    case R.id.tv_auto_location:
                        setAutoLocation();
                        return;
                    case R.id.tv_start_running:
                        startRun();
                        return;
                    case R.id.tv_stop_running:
                        stopRun();
                        return;
                    case R.id.tv_return:
                        returnToJisuanji();
                        return;
                    default:
                        break;
                }
            }
        };
//
        iv_play_1.setOnClickListener(listener);
        iv_play_2.setOnClickListener(listener);
        iv_play_3.setOnClickListener(listener);
        iv_card_num.setOnClickListener(listener);
        tv_auto_location.setOnClickListener(listener);
        tv_start_running.setOnClickListener(listener);
        tv_stop_running.setOnClickListener(listener);
        tv_return.setOnClickListener(listener);
        iv_logo.setOnTouchListener(new View.OnTouchListener()
        {
            private long touchDownTime = 0L;
            private float touchedX;
            private float touchedY;
            @Override
            public boolean onTouch(View paramView, MotionEvent motionEvent)
            {
                switch (motionEvent.getAction()){
                    case MotionEvent.ACTION_DOWN:
                        this.touchDownTime = System.currentTimeMillis();
                        this.touchedX = motionEvent.getX();
                        this.touchedY = motionEvent.getY();
                        break;
                    case MotionEvent.ACTION_UP:
                        long test = System.currentTimeMillis() - this.touchDownTime;
                        Log.e("------------->","test = "+test);
                        if (System.currentTimeMillis() - this.touchDownTime > 10000L)
                        {
                            MainActivity.this.jumpToChangeTextActivity();
                            return true;
                        }else{
                            int width = paramView.getWidth();
                            int height = paramView.getHeight();
                            MainActivity.this.setFangWei(this.touchedX, this.touchedY, width, height);
                        }
                        break;
                }
                return true;
            }
        });
    }
    public boolean onKeyDown(int paramInt, KeyEvent paramKeyEvent)
    {
        if (paramInt == 4)
        {
            moveTaskToBack(true);
            return true;
        }
        return super.onKeyDown(paramInt, paramKeyEvent);
    }
    @Override
    public void onResume(){
        super.onResume();
        String str = SharedPrefrenceUtil.getString(this, "homeTitleContent", "");
        if (!str.equals(""))
            this.tv_title.setText(str);
        getSavedPlayNumberData();
    }
    private void getSavedPlayNumberData()
    {
        String playWaysStr = SharedPrefrenceUtil.getString(this, "selectplayways", "");
        if(!playWaysStr.equals("")){
            try
            {
                JSONArray jsonArray = new JSONArray((String)playWaysStr);
                for(int i=0;i<jsonArray.length();i++){
                    JSONObject jsonObject = (JSONObject) jsonArray.get(i);
                    StringBuilder localStringBuilder = new StringBuilder();
                    PlayWay playWay= new PlayWay(jsonObject.getInt("type"), jsonObject.getInt("number"), jsonObject.getString("desContent"), jsonObject.getBoolean("isOpen"));
                    if(playWay.isOpen()){
                        this.playWay = playWay;
                        StringBuilder sb = new StringBuilder();
                        sb.append("档位\n");
                        sb.append(playWay.getNumber());
                        sb.append("张");
                        tv_card_num.setText(sb.toString());
                        tv_card_num.setTextColor(getResources().getColor(R.color.color_3a53bd));
                        iv_card_num.setImageResource(R.mipmap.play_method_selected_yellow);
                        break;
                    }
                }
                if(playWay==null){
                    this.playWay = null;
                    tv_card_num.setText("档位\n表");
                    tv_card_num.setTextColor(getResources().getColor(com.majiang.majianglibrary.R.color.color999999));
                    iv_card_num.setImageResource(R.mipmap.play_method_unselected);

                }
            }
            catch (JSONException localJSONException)
            {
                this.playWay = null;
                tv_card_num.setText("档位\n表");
                tv_card_num.setTextColor(getResources().getColor(com.majiang.majianglibrary.R.color.color999999));
                iv_card_num.setImageResource(R.mipmap.play_method_unselected);
            }
        }
    }
    private void isRuningJudge()
    {
        if (!SharedPrefrenceUtil.getBoolean(this, "isRunning", false))
            return;
        String runningInfo = SharedPrefrenceUtil.getString(this, "runningInfo", "");
        try
        {
            JSONObject jsonRunningInfo = new JSONObject(runningInfo);
            boolean isautoLocation = jsonRunningInfo.getBoolean("isAutoLocation");
            StringBuilder localStringBuilder = new StringBuilder();
            localStringBuilder.append("isAutoLocation = ");
            localStringBuilder.append(isautoLocation);
            Log.e("------------>", localStringBuilder.toString());
            if (isautoLocation)
                setAutoLocation();
            else
                setShouDongLocation(jsonRunningInfo.getInt("fangwei"));
            this.selectedPlay = jsonRunningInfo.getInt("selectedPlay");
            if (selectedPlay == 1)
                setPlay1();
            else if (selectedPlay == 2)
                setPlay2();
            else if (selectedPlay == 3)
                setPlay3();
            startRun();
        }
        catch (JSONException localJSONException)
        {
            throw new RuntimeException(localJSONException);
        }
    }
    private void jumpToActivity(Class<?> paramClass)
    {
        Intent localIntent = new Intent();
        localIntent.setClass(this, paramClass);
        startActivity(localIntent);
    }

    private void jumpToChangeTextActivity()
    {
        Intent localIntent = new Intent();
        localIntent.putExtra("changeLocation", 1);
        String str = SharedPrefrenceUtil.getString(this, "homeTitleContent", "");
        if (str.equals(""))
            localIntent.putExtra("originalText", getResources().getString(R.string.mainpage_title));
        else
            localIntent.putExtra("originalText", str);
        localIntent.setClass(this, XiuGaiWenBenNeiRongActivity.class);
        startActivity(localIntent);
    }
    private void returnToJisuanji()
    {
        Intent localIntent = new Intent();
        localIntent.setClass(this, JisuanjiActivity.class);
        startActivity(localIntent);
        finish();
    }
    private void saveRuningInfo()
    {
        boolean bool = this.isRunning;
        if (bool)
        {
            SharedPrefrenceUtil.saveBoolean(this, "isRunning", bool);
            JSONObject localJSONObject = new JSONObject();
            try
            {
                localJSONObject.put("selectedPlay", this.selectedPlay);
                localJSONObject.put("isAutoLocation", this.isAutoLocation);
                localJSONObject.put("fangwei", this.fangwei);
                SharedPrefrenceUtil.saveString(this, "runningInfo", localJSONObject.toString());
                return;
            }
            catch (JSONException localJSONException)
            {
                throw new RuntimeException(localJSONException);
            }
        }
        SharedPrefrenceUtil.saveBoolean(this, "isRunning", bool);
    }

    private void setAutoLocation()
    {
        if (this.isRunning)
            return;
        if (!this.isAutoLocation)
        {
            this.isAutoLocation = true;
            setShouDongLocation(-1);
            iv_auto_location_dot.setVisibility(View.VISIBLE);
            return;
        }
        cancelAutoLocation();
    }

    private void setFangWei(float paramFloat1, float paramFloat2, int paramInt1, int paramInt2)
    {
        StringBuilder localStringBuilder = new StringBuilder();
        localStringBuilder.append("touchedX=");
        localStringBuilder.append(paramFloat1);
        localStringBuilder.append(";touchedY=");
        localStringBuilder.append(paramFloat2);
        localStringBuilder.append(";width=");
        localStringBuilder.append(paramInt1);
        localStringBuilder.append(";height=");
        localStringBuilder.append(paramInt2);
        Log.e("----------->", localStringBuilder.toString());
        if (this.isRunning)
            return;
        float f1 = paramInt1 / 2;
        float f2 = paramFloat1 - f1;
        float f3 = paramInt2 / 2;
        float f4 = paramFloat2 - f3;
        if (paramFloat2 < f3)
        {
            if (paramFloat1 < f1)
            {
                if (Math.abs(f4) > Math.abs(f2))
                {
                    setShouDongLocation(3);
                    return;
                }
                setShouDongLocation(1);
                return;
            }
            if (Math.abs(f4) > Math.abs(f2))
            {
                setShouDongLocation(3);
                return;
            }
            setShouDongLocation(2);
            return;
        }
        if (paramFloat1 < f1)
        {
            if (Math.abs(f4) > Math.abs(f2))
            {
                setShouDongLocation(4);
                return;
            }
            setShouDongLocation(1);
            return;
        }
        if (Math.abs(f4) > Math.abs(f2))
        {
            setShouDongLocation(4);
            return;
        }
        setShouDongLocation(2);
    }

    private void setParams()
    {

        GlideUtil.loadGif(this, this.iv_running, R.mipmap.icon_running);
        GlideUtil.loadGif(this, this.iv_nan, R.mipmap.icon_fangwei);
        GlideUtil.loadGif(this, this.iv_bei, R.mipmap.icon_fangwei);
        GlideUtil.loadGif(this, this.iv_xi, R.mipmap.icon_fangwei);
        GlideUtil.loadGif(this, this.iv_dong, R.mipmap.icon_fangwei);
        GlideUtil.loadGif(this, this.iv_auto_location_dot, R.mipmap.icon_fangwei);
    }
    private void setPlay(TextView tv_play,ImageView iv_play, boolean paramBoolean)
    {
        if (!paramBoolean)
        {
            tv_play.setTextColor(Color.parseColor("#999999"));
            iv_play.setImageResource(R.mipmap.play_method_unselected);
            return;
        }
        tv_play.setTextColor(getResources().getColor(R.color.color_3a53bd));
        iv_play.setImageResource(R.mipmap.play_method_selected);
    }

    private void setPlay1()
    {
        if (this.isPlayOneOpen)
        {
            this.isPlayOneOpen = false;
            setPlay(this.tv_play_1,this.iv_play_1, false);
            this.selectedPlay = -1;
            return;
        }
        this.isPlayOneOpen = true;
        this.isPlayTwoOpen = false;
        this.isPlayThreeOpen = false;
        setPlay(this.tv_play_1,this.iv_play_1,true);
        setPlay(this.tv_play_2,this.iv_play_2, false);
        setPlay(this.tv_play_3,this.iv_play_3, false);
        this.selectedPlay = 1;
    }

    private void setPlay2()
    {
        if (this.isPlayTwoOpen)
        {
            this.isPlayTwoOpen = false;
            setPlay(this.tv_play_2, this.iv_play_2,false);
            this.selectedPlay = -1;
            return;
        }
        this.isPlayOneOpen = false;
        this.isPlayTwoOpen = true;
        this.isPlayThreeOpen = false;
        setPlay(this.tv_play_1, this.iv_play_1,false);
        setPlay(this.tv_play_2,this.iv_play_2, true);
        setPlay(this.tv_play_3,this.iv_play_3,false);
        this.selectedPlay = 2;
    }

    private void setPlay3()
    {
        if (this.isPlayThreeOpen)
        {
            this.isPlayThreeOpen = false;
            setPlay(this.tv_play_3,this.iv_play_3, false);
            this.selectedPlay = -1;
            return;
        }
        this.isPlayOneOpen = false;
        this.isPlayTwoOpen = false;
        this.isPlayThreeOpen = true;
        setPlay(this.tv_play_1,this.iv_play_1, false);
        setPlay(this.tv_play_2,this.iv_play_2,false);
        setPlay(this.tv_play_3,this.iv_play_3,true);
        this.selectedPlay = 3;
    }
    private void startRun()
    {
        if (this.isRunning)
            return;
        this.isRunning = true;
        saveRuningInfo();
        tv_start_running.setBackgroundResource(R.mipmap.button_unselected);
        tv_stop_running.setBackgroundResource(R.mipmap.button_selected);
        iv_running.setVisibility(View.VISIBLE);
        tv_running_hint_1.setVisibility(View.VISIBLE);
        tv_running_hint_2.setVisibility(View.VISIBLE);
        this.tv_hint_2.setTextColor(Color.parseColor("#000000"));
        this.tv_hint_2.setBackgroundResource(R.drawable.shape_balck);
    }

    private void stopAllPlay()
    {
        this.isPlayOneOpen = false;
        this.isPlayTwoOpen = false;
        this.isPlayThreeOpen = false;
        setPlay(this.tv_play_1,this.iv_play_1,false);
        setPlay(this.tv_play_2,this.iv_play_2, false);
        setPlay(this.tv_play_3,this.iv_play_3, false);
        this.selectedPlay = -1;
    }

    private void stopRun()
    {
        if (!isRunning)
            return;
        isRunning = false;
        saveRuningInfo();
        tv_start_running.setBackgroundResource(R.mipmap.button_selected);
        tv_stop_running.setBackgroundResource(R.mipmap.button_unselected);
        iv_running.setVisibility(View.INVISIBLE);
        tv_running_hint_1.setVisibility(View.INVISIBLE);
        tv_running_hint_2.setVisibility(View.INVISIBLE);
        tv_hint_2.setTextColor(Color.parseColor("#1537e4"));
        tv_hint_2.setBackgroundColor(Color.parseColor("#00000000"));
        stopAllPlay();
        setShouDongLocation(-1);
        cancelAutoLocation();
    }
    public void setShouDongLocation(int fangwei)
    {
        this.fangwei = fangwei;
        if ((fangwei != -1) && (this.isAutoLocation))
            cancelAutoLocation();
        this.iv_nan.setVisibility(View.INVISIBLE);
        this.iv_bei.setVisibility(View.INVISIBLE);
        this.iv_xi.setVisibility(View.INVISIBLE);
        this.iv_dong.setVisibility(View.INVISIBLE);
        if(fangwei==1){
            this.iv_nan.setVisibility(View.VISIBLE);
        }
        if(fangwei==2){
            this.iv_bei.setVisibility(View.VISIBLE);
        }
        if(fangwei==3){
            this.iv_xi.setVisibility(View.VISIBLE);
        }
        if(fangwei==4){
            this.iv_dong.setVisibility(View.VISIBLE);
        }
    }
    private void cancelAutoLocation()
    {
        this.isAutoLocation = false;
        this.iv_auto_location_dot.setVisibility(View.INVISIBLE);
    }
}