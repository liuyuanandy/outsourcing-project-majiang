package com.majiang.majianglibrary;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

import com.majiang.majianglibrary.scale.Layout;
import com.majiang.majianglibrary.scale.ScreenUtil;


public class ShiYongXuZhiActivity extends AppCompatActivity {

    private ImageView iv_return,iv_qr;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.shiyongxuzhi);
        ScreenUtil.setLayoutNum(this);
        iv_return = findViewById(R.id.iv_return);
        iv_qr = findViewById(R.id.iv_qr);
        int width = Layout.getScale(720)-2*DemissionUtil.Dp2Px(this,50);
        int height = width*577/634;
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(width,height);
        p.leftMargin = DemissionUtil.Dp2Px(this,50);
        p.topMargin = DemissionUtil.Dp2Px(this,50);
        iv_qr.setLayoutParams(p);
        View.OnClickListener listener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (v.getId() == R.id.iv_return) {
                    ShiYongXuZhiActivity.this.finish();
                }
            }
        };
        iv_return.setOnClickListener(listener);
        iv_qr.setOnClickListener(listener);

    }
}
