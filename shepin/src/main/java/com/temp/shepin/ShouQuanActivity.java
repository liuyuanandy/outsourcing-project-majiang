package com.temp.shepin;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ShouQuanActivity extends AppCompatActivity {

    private TextView tv_cancel,tv_sure;
    private EditText et_input;
    private TwoButtonDialogFragment twoButtonDialogFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.input_shouquan);
        ImmerseLayoutUtil.setImmerseLayout(this,findViewById(R.id.main));
        et_input = findViewById(R.id.et_input);
        tv_cancel = findViewById(R.id.tv_cancel);
        tv_sure = findViewById(R.id.tv_sure);
        View.OnClickListener listener = new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                switch (view.getId()){
                    case R.id.tv_cancel:
                        finish();
                        break;
                    case R.id.tv_sure:
                        jihuo();
                        break;
                }
            }
        };
        tv_cancel.setOnClickListener(listener);
        tv_sure.setOnClickListener(listener);
        et_input.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                String input = et_input.getText().toString().trim();
                if(input.equals("0318")){
                    twoButtonDialogFragment = DialogUtil.showTwoButtonDialog(ShouQuanActivity.this,twoButtonDialogFragment);

                }
            }
        });

    }
    private void jihuo(){
        String input = et_input.getText().toString().trim();
        if(input.equals("")){
            Toast.makeText(this,"请输入系统激活码",Toast.LENGTH_SHORT).show();
        }else if(input.equals("0318")){
            twoButtonDialogFragment = DialogUtil.showTwoButtonDialog(this,twoButtonDialogFragment);

        }else{
            Toast.makeText(this,"系统激活码错误",Toast.LENGTH_SHORT).show();
        }

    }
}
