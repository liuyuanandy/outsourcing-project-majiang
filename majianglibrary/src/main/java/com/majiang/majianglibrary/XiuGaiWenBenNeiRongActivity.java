package com.majiang.majianglibrary;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class XiuGaiWenBenNeiRongActivity extends AppCompatActivity {

    private ImageView iv_return;
    private EditText et_text;
    private TextView tv_orignal,tv_sure;

    private int changeLocation;//1.修改首页顶部的文本；2修改打色认方位不留牌文本;3.修改选择张数;4.修改72张牌玩法文本,5.修改最后一张翻停用文本
    private String originalText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.xiugaiwenbneneirong);
        changeLocation = this.getIntent().getIntExtra("changeLocation",1);
        originalText = this.getIntent().getStringExtra("originalText");
        iv_return = findViewById(R.id.iv_return);
        et_text = findViewById(R.id.et_text);
        tv_orignal = findViewById(R.id.tv_orignal);
        tv_sure = findViewById(R.id.tv_sure);
        tv_orignal.setText("原文本内容:"+originalText);
        View.OnClickListener listener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int id = v.getId();
                if (id == R.id.iv_return) {
                    XiuGaiWenBenNeiRongActivity.this.finish();
                } else if (id == R.id.tv_sure) {
                    setText();
                }

            }
        };
        iv_return.setOnClickListener(listener);
        tv_sure.setOnClickListener(listener);
    }
    private void setText(){
        String inputStr = et_text.getText().toString().trim();
        if(inputStr.equals("")){
            Toast.makeText(this, "请输入新文本内容", Toast.LENGTH_SHORT).show();
            return;
        }
        switch(changeLocation){
            case 1:
                SharedPrefrenceUtil.saveString(XiuGaiWenBenNeiRongActivity.this,"homeTitleContent",inputStr);
                break;
            case 2:
                SharedPrefrenceUtil.saveString(XiuGaiWenBenNeiRongActivity.this,"daSeRenFangWeiBuLiuPaiContent",inputStr);
                break;
            case 3:
                SharedPrefrenceUtil.saveString(XiuGaiWenBenNeiRongActivity.this,"xuanZheZhangShuContent",inputStr);
                break;
            case 4:
                SharedPrefrenceUtil.saveString(XiuGaiWenBenNeiRongActivity.this,"72ZhangPaiWanFaContent",inputStr);
                break;
            case 5:
                SharedPrefrenceUtil.saveString(XiuGaiWenBenNeiRongActivity.this,"zuiHouYiZhangFanTingYongContent",inputStr);
                break;
        }
        Toast.makeText(this, "文本修改成功", Toast.LENGTH_SHORT).show();
        finish();
    }
}
