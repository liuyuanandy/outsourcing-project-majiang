package com.temp.shepin;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import java.util.HashMap;

import androidx.fragment.app.DialogFragment;

public class TwoButtonDialogFragment extends DialogFragment {

    public long lasttimeShow;
    private TextView tv_title, tv_no, tv_yes;

    private HashMap map;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // TODO: inflate a fragment view
        super.onCreateView(inflater, container, savedInstanceState);
        getDialog().requestWindowFeature(Window.FEATURE_NO_TITLE);//设置无标题栏
        View view = getLayoutInflater().inflate(
                R.layout.dialog_two_button, null);
        init(view);
        //可以用RelativeScaleUtil在这里进行控件缩放
        return view;
    }

    private void init(View view) {
        getAllViews(view);
        setListeners();
    }

    private void getAllViews(View view) {
        tv_title = view.findViewById(R.id.tv_title);
        tv_no = view.findViewById(R.id.tv_no);
        tv_yes = view.findViewById(R.id.tv_yes);
    }
    private void setListeners() {
        View.OnClickListener listener = v -> {
            switch (v.getId()) {
                case R.id.tv_no:
                    onNo();
                    break;
                case R.id.tv_yes:
                    onYes();
                    break;
            }
        };
        tv_no.setOnClickListener(listener);
        tv_yes.setOnClickListener(listener);
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override
    public void onStart() {
        super.onStart();
        setDialog();
    }

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {//viewpager+fragment 时会执行此方法
        super.setUserVisibleHint(isVisibleToUser);
        if (isVisibleToUser) {
            //可以调用刷新数据 或进行控件缩放
        }
        Log.e("--------------->", "ViewPagerFragment1 setUserVisibleHint" + isVisibleToUser);
    }

    @Override
    public void onHiddenChanged(boolean hidden) {//transcation.hide和transcation.show会执行此方法
        super.onHiddenChanged(hidden);
        if (!isHidden()) {
            //可以调用刷新数据 或进行控件缩放
        }
        Log.e("--------------->", "ViewPagerFragment1 onHiddenChanged" + hidden);
    }

    //设置参数
    private void setDialog() {
        Window window = getDialog().getWindow();
        WindowManager.LayoutParams params = window.getAttributes();
        params.gravity = Gravity.CENTER;
        params.width = WindowManager.LayoutParams.MATCH_PARENT;
        params.height = WindowManager.LayoutParams.WRAP_CONTENT;
        params.dimAmount = 0.2f;//设置dialog以外背景的透明度
        window.setAttributes(params);
        window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        this.setCancelable(false);
    }

    public void setMap(HashMap map) {
        this.map = map;
    }

    private void onNo() {
        dismiss();

    }

    private void onYes() {
        getActivity().finish();
    }

    public void onResume() {
        super.onResume();
    }


}
