package com.majiang.majianglibrary;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class JinDuXuanChuanActivity extends AppCompatActivity {

    private ImageView iv_return;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.jinduxuanchuan);
        View root = findViewById(R.id.root);
        ImmerseLayoutUtil.setImmerseLayout(this,root);
        iv_return = findViewById(R.id.iv_return);
        View.OnClickListener listener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (v.getId() == R.id.iv_return) {
                    JinDuXuanChuanActivity.this.finish();
                }
            }
        };
        iv_return.setOnClickListener(listener);
    }
}