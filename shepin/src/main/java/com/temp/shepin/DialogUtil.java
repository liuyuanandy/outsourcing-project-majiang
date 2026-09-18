package com.temp.shepin;

import android.util.Log;

import java.util.HashMap;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;

public class DialogUtil {
    public static void dismissDialogFragment(DialogFragment dialogFragment){
        if(dialogFragment!=null&&dialogFragment.isAdded()){
            Log.e("------------->","isAdded");
            dialogFragment.dismiss();
        }else{
            Log.e("------------->","not added");
        }
    }
    /**
     *
     * @param context
     * @param dialog
     * @return
     */
    public synchronized static TwoButtonDialogFragment showTwoButtonDialog(FragmentActivity context, TwoButtonDialogFragment dialog){
        if(dialog!=null&&System.currentTimeMillis()-dialog.lasttimeShow<200){//防止快速点击
            return dialog;
        }
        if(dialog==null){
            dialog = new TwoButtonDialogFragment();
            String tag = dialog.getClass().getSimpleName();
            dialog.show(context.getSupportFragmentManager(),tag);
        }else{
            String tag = dialog.getClass().getSimpleName();
            if(dialog.isAdded()){
                if(!dialog.isVisible()&&!dialog.isRemoving()){
                    context.getSupportFragmentManager().beginTransaction().remove(dialog);
                    dialog.show(context.getSupportFragmentManager(),tag);
                }
            }else{
                if(!dialog.isVisible()&&!dialog.isRemoving()){
                    dialog.show(context.getSupportFragmentManager(),tag);
                }
            }
        }
        dialog.lasttimeShow = System.currentTimeMillis();
        return dialog;
    }
}

