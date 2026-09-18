package com.majiang.majianglibrary;

import android.content.Intent;
import android.graphics.Path;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import com.majiang.majianglibrary.bean.DrawingView;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONException;

import java.util.ArrayList;

public class SinAcivity extends AppCompatActivity {

    private ImageView iv_return;
    private DrawingView drawingView;
    private TextView tv_phone_hint;
    private EditText tv_phone;
    private TextView tv_clear,tv_save;
    private LinearLayout linear_bottom;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.sin);
        iv_return = findViewById(R.id.iv_return);
        drawingView = findViewById(R.id.drawingView);
        tv_phone_hint = findViewById(R.id.tv_phone_hint);
        tv_phone = findViewById(R.id.tv_phone);

        tv_clear = findViewById(R.id.tv_clear);
        tv_save = findViewById(R.id.tv_save);
        linear_bottom = findViewById(R.id.linear_bottom);

        View.OnClickListener listener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int id = v.getId();
                if (id == R.id.iv_return) {
                    SinAcivity.this.finish();
                } else if (id == R.id.tv_save) {
                    savePath();
                }else if(id==R.id.tv_clear){
                    drawingView.clear();
                }else if(id==R.id.tv_phone_hint){
//                    String usePeoplePheneNumber = SharedPrefrenceUtil.getString(SinAcivity.this,"usePeoplePheneNumber","");
//                    if(usePeoplePheneNumber.equals("")){
//                        Intent in = new Intent();
//                        in.setClass(SinAcivity.this,PhoneNumberSetActivity.class);
//                        startActivity(in);
//                    }
                }
            }
        };
        iv_return.setOnClickListener(listener);
        tv_save.setOnClickListener(listener);
        tv_clear.setOnClickListener(listener);
        tv_phone_hint.setOnClickListener(listener);
        String sinedString = SharedPrefrenceUtil.getString(SinAcivity.this,"signature1","");
        String usePeoplePhoneNumber = SharedPrefrenceUtil.getString(SinAcivity.this,"UsePeoplePhoneNumber","");
        if(!sinedString.equals("")){
            drawingView.setPath(PathUtil.stringToPath(sinedString));
            drawingView.setSined(true);
            linear_bottom.setVisibility(View.GONE);
            tv_phone.setEnabled(false);
            tv_phone.setText(usePeoplePhoneNumber);
        }
        setText1();
    }

    private void setText1(){
       TextView tv_text1 = findViewById(R.id.tv_text1);
        SpannableString sp = new SpannableString(getResources().getString(R.string.yontuchengnuo));
        ForegroundColorSpan span = new ForegroundColorSpan(getResources().getColor(R.color.colorB33026));
        sp.setSpan(span,34,69, Spanned.SPAN_EXCLUSIVE_INCLUSIVE);
        ForegroundColorSpan span2 = new ForegroundColorSpan(getResources().getColor(R.color.colorB33026));
        sp.setSpan(span2,125,153, Spanned.SPAN_EXCLUSIVE_INCLUSIVE);
        tv_text1.setText(sp);
    }
    @Override
    public void onResume(){
        super.onResume();
    }
    private void savePath(){
        Path path1 = drawingView.getPath();

        if(path1.isEmpty()){
            Toast.makeText(this,"签名为空,请签名",Toast.LENGTH_SHORT).show();
            return ;
        }
        String phoneNumber  =tv_phone.getText().toString();
        if(phoneNumber.equals("")){
            Toast.makeText(this, "请输入使用人电话", Toast.LENGTH_SHORT).show();
            return;
        }
        if(phoneNumber.length()!=11){
            Toast.makeText(this, "请输入11位手机号", Toast.LENGTH_SHORT).show();
            return;
        }
        String pathStringContent1 = PathUtil.pathToString(drawingView.getOptions());

        SharedPrefrenceUtil.saveString(SinAcivity.this,"signature1",pathStringContent1);
        SharedPrefrenceUtil.saveString(SinAcivity.this,"UsePeoplePhoneNumber",phoneNumber);
        linear_bottom.setVisibility(View.GONE);
        drawingView.setSined(true);
        tv_phone.setEnabled(false);
        Toast.makeText(this,"签名已保存",Toast.LENGTH_SHORT).show();
    }
}
