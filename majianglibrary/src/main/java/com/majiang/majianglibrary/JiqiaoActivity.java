package com.majiang.majianglibrary;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class JiqiaoActivity extends AppCompatActivity {

    private ImageView iv_return;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.jiqiao);
        iv_return = findViewById(R.id.iv_return);
        View.OnClickListener listener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (v.getId() == R.id.iv_return) {
                    JiqiaoActivity.this.finish();
                }
            }
        };
        iv_return.setOnClickListener(listener);
    }
}
