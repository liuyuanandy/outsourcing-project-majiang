package com.majiang.majianglibrary.dialog;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;

import com.majiang.majianglibrary.R;
import com.majiang.majianglibrary.SharedPrefrenceUtil;

import java.util.HashMap;
import java.util.Random;

public class TwoButtonDialogFragment extends DialogFragment {

    public long lasttimeShow;
    private ProgressBar progress;
    private TextView tv_title, tv_no, tv_yes;

    private String title;
    private boolean isRefreshing;
    private Handler handler;
    private int type=1;//1 数据刷新 ；4 取消刷新数据 ；2.程序更新提交;3.程序更新完成
    private OnYesClickedListener listener;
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
                R.layout.dialog_two_button, null);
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
        progress = view.findViewById(R.id.progress);
        tv_no = view.findViewById(R.id.tv_no);
        tv_yes = view.findViewById(R.id.tv_yes);
    }
    private void setParams(){
        if(type==1){
            tv_title.setText("刷新数据");
        }else if(type==2){
            tv_title.setText("程序更新提交");
        }else if(type==3){
            tv_title.setText("网页更新完成");
        }else if(type==4){
            tv_title.setText("刷新数据");
        }
        handler = new Handler();
    }

    private void setListeners() {
        View.OnClickListener listener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int id = v.getId();
                if (id == R.id.tv_no) {
                    onNo();
                } else if (id == R.id.tv_yes) {
                    onYes();
                }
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


    private void onNo(){
        if(!isRefreshing){
            dismiss();
        }
    }
    private void onYes(){
        if(type==1){
            if(!isRefreshing){
                isRefreshing = true;
            }
            progress.setVisibility(View.VISIBLE);
            tv_title.setText("正在刷新");
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    progress.setVisibility(View.GONE);
                    tv_title.setText("刷新完成");
                }
            }, 3000);
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    SharedPrefrenceUtil.saveBoolean(getActivity(),"lockStartRunning",true);
                    isRefreshing = false;
                    dismiss();
                }
            }, 4200);
        }else if(type==2){
            if(!isRefreshing){
                isRefreshing = true;
            }
            progress.setVisibility(View.VISIBLE);
            tv_title.setText("正在提交");
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    progress.setVisibility(View.GONE);
                    tv_title.setText("提交完成");
                }
            }, 3000);
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    SharedPrefrenceUtil.saveBoolean(getContext(),"networkUpadting",true);
                    isRefreshing = false;
                    if(listener!=null){
                        listener.onClickYes(type);
                    }
                    dismiss();
                }
            }, 4200);
        }else if(type==3){
            if(!isRefreshing){
                isRefreshing = true;
            }
            progress.setVisibility(View.VISIBLE);
            tv_title.setText("正在提交");
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    progress.setVisibility(View.GONE);
                    tv_title.setText("提交完成");
                }
            }, 3000);
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    SharedPrefrenceUtil.saveBoolean(getContext(),"networkUpadting",false);
                    isRefreshing = false;
                    if(listener!=null){
                        listener.onClickYes(type);
                    }
                    dismiss();
                }
            }, 4200);
        }else if(type==4){
            if(!isRefreshing){
                isRefreshing = true;
            }
            progress.setVisibility(View.VISIBLE);
            tv_title.setText("正在刷新");
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    progress.setVisibility(View.GONE);
                    tv_title.setText("刷新完成");
                }
            }, 3000);
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    SharedPrefrenceUtil.saveBoolean(getActivity(),"lockStartRunning",false);
                    isRefreshing = false;
                    dismiss();
                }
            }, 4200);
        }

    }
    public void onResume(){
        super.onResume();
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setListener(OnYesClickedListener listener) {
        this.listener = listener;
    }

    public interface OnYesClickedListener{
        public void onClickYes(int type);
    }
}
