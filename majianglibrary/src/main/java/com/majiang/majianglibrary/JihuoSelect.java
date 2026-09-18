package com.majiang.majianglibrary;

import android.widget.TextView;

public class JihuoSelect {
    private TextView tv;
    private boolean isSelected;

    public JihuoSelect(TextView tv,boolean isSelected){
        this.tv = tv;
        this.isSelected = isSelected;
    }
    public TextView getTv() {
        return tv;
    }

    public void setTv(TextView tv) {
        this.tv = tv;
    }

    public boolean isSelected() {
        return isSelected;
    }

    public void setSelected(boolean selected) {
        isSelected = selected;
    }
}
