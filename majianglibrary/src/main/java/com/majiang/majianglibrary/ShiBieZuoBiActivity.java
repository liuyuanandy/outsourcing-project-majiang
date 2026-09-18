package com.majiang.majianglibrary;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class ShiBieZuoBiActivity extends AppCompatActivity {

    private ImageView iv_return;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.shibiezuobi);
        iv_return = findViewById(R.id.iv_return);
        View.OnClickListener listener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (v.getId() == R.id.iv_return) {
                    ShiBieZuoBiActivity.this.finish();
                }
            }
        };
        iv_return.setOnClickListener(listener);
    }
}
