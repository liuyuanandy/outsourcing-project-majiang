package com.majiang.majianglibrary;

import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.majiang.majianglibrary.scale.FrameLayoutUtil;
import com.majiang.majianglibrary.scale.Layout;
import com.majiang.majianglibrary.scale.ScreenUtil;

import org.json.JSONArray;
import org.json.JSONException;

import java.util.ArrayList;

public class LocationSettingActivity extends AppCompatActivity {
    private TextView tv_exit;
    private ImageView iv_location_back,iv_xi,iv_bei,iv_nan,iv_dong;
    private ImageView iv_zidong;
    private View v_xi,v_bei,v_nan,v_dong;
    private Switch switch_shoudong,switch_zidong;
    private int way = 0;//1手动选择方位 2自动选择方位
    private ArrayList<View> scaleViews = new ArrayList<>();
    private ArrayList<View> scaleTextViews = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.location_setting);
        ScreenUtil.setLayoutNum(this);
        init();

    }
    public void init(){
        getALlViews();
        setParams();
        setScaleViews();
        setListener();
        setShouDongLocation(0);
        getSavedData();
    }


    public void getALlViews() {
        tv_exit = findViewById(R.id.tv_exit);
        switch_shoudong = findViewById(R.id.switch_shoudong);
        switch_zidong = findViewById(R.id.switch_zidong);
        v_xi = findViewById(R.id.v_xi);
        v_bei = findViewById(R.id.v_bei);
        v_nan = findViewById(R.id.v_nan);
        v_dong = findViewById(R.id.v_dong);
        iv_location_back = findViewById(R.id.iv_location_back);
        iv_xi = findViewById(R.id.iv_xi);
        iv_bei = findViewById(R.id.iv_bei);
        iv_nan = findViewById(R.id.iv_nan);
        iv_dong = findViewById(R.id.iv_dong);
        iv_zidong = findViewById(R.id.iv_zidong);

    }
    private void setParams(){
        GlideUtil.loadGif(this,iv_nan,R.drawable.greendot);
        GlideUtil.loadGif(this,iv_bei,R.drawable.greendot);
        GlideUtil.loadGif(this,iv_xi,R.drawable.greendot);
        GlideUtil.loadGif(this,iv_dong,R.drawable.greendot);
        GlideUtil.loadGif(this,iv_zidong,R.drawable.greendot);

        LinearLayout.LayoutParams p  =new LinearLayout.LayoutParams(Layout.getScale(26),Layout.getScale(26));
        p.gravity = Gravity.CENTER_VERTICAL;
        p.leftMargin = Layout.getScale(20);
        iv_zidong.setLayoutParams(p);
    }
    public void setScaleViews() {
        scaleViews.add(v_xi);
        scaleViews.add(v_bei);
        scaleViews.add(v_nan);
        scaleViews.add(v_dong);

        scaleViews.add(iv_location_back);
        scaleViews.add(iv_xi);
        scaleViews.add(iv_bei);
        scaleViews.add(iv_nan);
        scaleViews.add(iv_dong);

        FrameLayoutUtil.scale(scaleViews, FrameLayoutUtil.X_CENTER, FrameLayoutUtil.Y_TOP);
        FrameLayoutUtil.scale(scaleTextViews, FrameLayoutUtil.X_CENTER, FrameLayoutUtil.Y_TOP, FrameLayoutUtil.TYPE_TEXT_VIEW);
    }
    public void setListener(){
        View.OnClickListener listener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int id = v.getId();
                if (id == R.id.tv_exit) {
                    LocationSettingActivity.this.finish();
                } else if (id == R.id.v_nan) {
                    setShouDongLocation(1);
                } else if (id == R.id.v_bei) {
                    setShouDongLocation(2);
                } else if (id == R.id.v_xi) {
                    setShouDongLocation(3);
                } else if (id == R.id.v_dong) {
                    setShouDongLocation(4);
                }
            }
        };
        tv_exit.setOnClickListener(listener);
        v_nan.setOnClickListener(listener);
        v_bei.setOnClickListener(listener);
        v_xi.setOnClickListener(listener);
        v_dong.setOnClickListener(listener);

        CompoundButton.OnCheckedChangeListener onCheckedChangeListener =new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                int id = buttonView.getId();
                if (id == R.id.switch_shoudong) {
                    if (isChecked) {
                        way = 1;
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                switch_zidong.setChecked(false);
                                int location = SharedPrefrenceUtil.getInt(LocationSettingActivity.this, "location", 0);
                                Log.e("------------->", "location==" + location);
                                setShouDongLocation(location);
                            }

                        });

                    } else {
                        if (!switch_zidong.isChecked()) {
                            way = 0;
                        }
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                setShouDongLocation(0);
                            }
                        });
                    }

                    lock();
                } else if (id == R.id.switch_zidong) {
                    if (isChecked) {
                        way = 2;
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                if (switch_shoudong.isChecked()) {
                                    switch_shoudong.setChecked(false);
                                }
                                setShouDongLocation(0);
                                setZidongLocation();
                            }
                        });
                    } else {
                        if (!switch_shoudong.isChecked()) {
                            way = 0;
                        }
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                setZidongLocation();
                            }
                        });
                    }
                    lock();
                }
            }
        };
        switch_shoudong.setOnCheckedChangeListener(onCheckedChangeListener);
        switch_zidong.setOnCheckedChangeListener(onCheckedChangeListener);
    }
    private void lock(){
        JSONArray jsonArray = new JSONArray();
        jsonArray.put(switch_shoudong.isChecked());
        jsonArray.put(switch_zidong.isChecked());
        Log.e("-------------->","play jsonArray = "+jsonArray.toString());
        SharedPrefrenceUtil.saveString(this,"playLocation",jsonArray.toString());
    }
    private void getSavedData(){
        String jsonString = SharedPrefrenceUtil.getString(this,"playLocation","");
        if(!jsonString.equals("")){
            try {
                JSONArray jsonArray = new JSONArray(jsonString);
                switch_shoudong.setChecked((boolean)jsonArray.get(0));
                switch_zidong.setChecked((boolean)jsonArray.get(1));
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }
    }
    public void setShouDongLocation(int position){
        iv_nan.setVisibility(View.INVISIBLE);
        iv_bei.setVisibility(View.INVISIBLE);
        iv_xi.setVisibility(View.INVISIBLE);
        iv_dong.setVisibility(View.INVISIBLE);
        if(way==1){
            switch (position){
                case 1:
                    iv_nan.setVisibility(View.VISIBLE);
                    break;
                case 2:
                    iv_bei.setVisibility(View.VISIBLE);
                    break;
                case 3:
                    iv_xi.setVisibility(View.VISIBLE);
                    break;
                case 4:
                    iv_dong.setVisibility(View.VISIBLE);
                    break;
            }
            SharedPrefrenceUtil.saveInt(this,"location",position);
        }
    }
    private void setZidongLocation(){
        if(way==2){
            iv_zidong.setVisibility(View.VISIBLE);
        }else{
            iv_zidong.setVisibility(View.INVISIBLE);
        }
    }
}
