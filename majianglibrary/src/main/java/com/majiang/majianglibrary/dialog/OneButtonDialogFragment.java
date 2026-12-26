package com.majiang.majianglibrary.dialog;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;

import com.majiang.majianglibrary.PasswordInputActivity;
import com.majiang.majianglibrary.R;
import com.majiang.majianglibrary.SharedPrefrenceUtil;

import java.util.Objects;

public class OneButtonDialogFragment extends DialogFragment {

    public long lasttimeShow;
    private TextView tv_title, tv_yes;

    private String title;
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
                R.layout.dialog_one_button, null);
        init(view);
        //可以用RelativeScaleUtil在这里进行控件缩放
        return view;
    }

    private void init(View view) {
        getAllViews(view);
        setListeners();
        setParams();
    }

    private void getAllViews(View view) {
        tv_title = view.findViewById(R.id.tv_title);
        tv_yes = view.findViewById(R.id.tv_yes);
    }
    private void setParams(){
        handler = new Handler();
        setTitleContent();
    }
    private void setTitleContent(){
        String content1 = getResources().getString(R.string.dialog_suoding_title_1);
        String content2 = getResources().getString(R.string.dialog_suoding_title_2);
        String content3 = getResources().getString(R.string.dialog_suoding_title_3);
        int mainPageType = SharedPrefrenceUtil.getInt(getActivity(),"mainPageType",1);
        String content = "";
        switch (mainPageType){
            case 1:
                content = content1;
                break;
            case 2:
                content = content2;
                break;
            case 3:
                content = content3;
                break;
            default:
                content= content1;
        }
        SpannableString sp = new SpannableString(content);
        //设置文本大小
        RelativeSizeSpan span1 = new RelativeSizeSpan(2);
        RelativeSizeSpan span2 = new RelativeSizeSpan(2);
        ForegroundColorSpan span3 = new ForegroundColorSpan(getResources().getColor(R.color.color2ca50b));
        ForegroundColorSpan span4 = new ForegroundColorSpan(getResources().getColor(R.color.color2ca50b));
        StyleSpan span5 = new StyleSpan(Typeface.BOLD);
        StyleSpan span6 = new StyleSpan(Typeface.BOLD);
        int position1  = 0;
        int position2 = 0;
        switch (mainPageType){
            case 1:
                position1 = content.indexOf("揭秘咨询");
                position2 = content.indexOf("询",position1+4);
                sp.setSpan(span1,position1,position1+4, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                sp.setSpan(span2,position2,position2+1, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                sp.setSpan(span3,position1,position1+4, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                sp.setSpan(span4,position2,position2+1, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                sp.setSpan(span5,position1,position1+4, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                sp.setSpan(span6,position2,position2+1, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                break;
            case 2:
                position1 = content.indexOf("揭秘咨询服务");
                position2 = content.indexOf("服务",position1+6);
                sp.setSpan(span1,position1,position1+6, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                sp.setSpan(span2,position2,position2+2, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                sp.setSpan(span3,position1,position1+6, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                sp.setSpan(span4,position2,position2+2, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                sp.setSpan(span5,position1,position1+6, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                sp.setSpan(span6,position2,position2+2, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                break;
            case 3:
                position1 = content.indexOf("戒赌揭秘咨询服务");
                position2 = content.indexOf("服务",position1+8);
                sp.setSpan(span1,position1,position1+8, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                sp.setSpan(span2,position2,position2+2, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                sp.setSpan(span3,position1,position1+8, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                sp.setSpan(span4,position2,position2+2, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                sp.setSpan(span5,position1,position1+8, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                sp.setSpan(span6,position2,position2+2, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                break;
            default:
                position1 = content.indexOf("揭秘咨询");
                position2 = content.indexOf("询",position1+4);
                sp.setSpan(span1,position1,position1+4, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                sp.setSpan(span2,position2,position2+1, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                sp.setSpan(span3,position1,position1+4, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                sp.setSpan(span4,position2,position2+1, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                sp.setSpan(span5,position1,position1+4, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                sp.setSpan(span6,position2,position2+1, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                break;
        }


        //设置文本
        tv_title.setText(sp);
    }
    private void setListeners() {
        View.OnClickListener listener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int id = v.getId();
                if (id == R.id.tv_yes) {
                    onYes();
                }
            }
        };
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
        this.setCancelable(true);
    }
    private void onYes(){
        if(getActivity() instanceof PasswordInputActivity){
            SharedPrefrenceUtil.saveLong(getContext(),"lockSettingsTime",System.currentTimeMillis());//锁定设置时的时间
            SharedPrefrenceUtil.saveBoolean(getContext(),"lockSettings",true);//锁定设置
            ((PasswordInputActivity)getActivity()).startRun();
        }
    }
    public void onResume(){
        super.onResume();
    }
}
