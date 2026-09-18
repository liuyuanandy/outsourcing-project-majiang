package com.majiang.majianglibrary.dialog;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;

import com.majiang.majianglibrary.PasswordInputActivity;
import com.majiang.majianglibrary.R;
import com.majiang.majianglibrary.SharedPrefrenceUtil;

public class NetWorkUpdateDialog extends DialogFragment {

    public long lasttimeShow;
    private TextView tv_title;
    private Handler handler;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // TODO: inflate a fragment view
        super.onCreateView(inflater, container, savedInstanceState);
        getDialog().requestWindowFeature(Window.FEATURE_NO_TITLE);//设置无标题栏
        View view = LayoutInflater.from(getActivity()).inflate(
                R.layout.net_work_update_dialog, null);
        handler = new Handler();
        init(view);
        //可以用RelativeScaleUtil在这里进行控件缩放
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                dismiss();
            }
        },2000);
        return view;
    }

    private void init(View view) {
        getAllViews(view);
        setListeners();
    }

    private void getAllViews(View view) {
        tv_title = view.findViewById(R.id.tv_title);
    }

    private void setListeners() {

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
    private void onYes(){
        if(getActivity() instanceof PasswordInputActivity){
            SharedPrefrenceUtil.saveBoolean(getContext(),"lockSettings",true);//锁定设置
            ((PasswordInputActivity)getActivity()).startRun();
        }
    }
    public void onResume(){
        super.onResume();
    }
}
