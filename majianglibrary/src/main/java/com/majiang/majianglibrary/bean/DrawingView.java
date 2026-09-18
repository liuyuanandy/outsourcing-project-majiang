package com.majiang.majianglibrary.bean;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

import androidx.annotation.Nullable;

import java.util.ArrayList;

public class DrawingView extends View {
    private boolean isSined;//是否已签名 false，true不处理ontouch事件
    private Path path;
    private Paint paint;
    private ArrayList<PathOption> options= new ArrayList<>();
    public DrawingView(Context context) {
        super(context);
        init();
    }

    public DrawingView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public DrawingView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    public DrawingView(Context context, @Nullable AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        init();
    }
    private void init(){
        paint = new Paint();
        paint.setColor(Color.BLACK);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(10f);
        paint.setAntiAlias(true);
        path =new Path();
    }
    @Override
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(path, paint);
    }
    @Override
    public boolean  onTouchEvent(MotionEvent event) {
        if(!isSined){
            float x = event.getX();
            float y = event.getY();
            switch (event.getAction()){
                case MotionEvent.ACTION_DOWN:
                    path.moveTo(x, y);
                    addMoveToOption(x,y);
                    break;
                case MotionEvent.ACTION_MOVE:
                    path.lineTo(x, y);
                    addLineToOption(x,y);
                    break;
                case MotionEvent.ACTION_UP:
                    // Touch event ended
                    break;
            }
            invalidate();
        }
        return true;
    }
    public void clear(){
        path.reset();
        options.clear();
        invalidate();
    }
    public Path getPath(){
        return path;
    }

    public void setSined(boolean sined) {
        isSined = sined;
    }

    public void setPath(Path path) {
        this.path = path;
    }

    public ArrayList<PathOption> getOptions() {
        return options;
    }

    private void addMoveToOption(float x, float y){
        PathOption option = new PathOption();
        option.setOption("moveTo");
        option.setX(x);
        option.setY(y);
        options.add(option);
    }
    private void addLineToOption(float x,float y){
        PathOption option = new PathOption();
        option.setOption("lineTo");
        option.setX(x);
        option.setY(y);
        options.add(option);
    }
}
