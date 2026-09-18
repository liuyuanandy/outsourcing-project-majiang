package com.majiang.majianglibrary;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class QianshuJieMiActivity extends AppCompatActivity {

    private ImageView iv_return;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.qianshujiemi);
        View root = findViewById(R.id.root);
        ImmerseLayoutUtil.setImmerseLayout(this,root);
        iv_return = findViewById(R.id.iv_return);
        View.OnClickListener listener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (v.getId() == R.id.iv_return) {
                    QianshuJieMiActivity.this.finish();
                }
            }
        };
        iv_return.setOnClickListener(listener);
    }

}
