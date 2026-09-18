package com.majiang.majianglibrary;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class PlayNumAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private Context context;
    private ArrayList<PlayWay> playWays;

    public PlayNumAdapter(Context context, ArrayList<PlayWay> playWays) {
        this.context = context;
        this.playWays = playWays;
    }

    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        RecyclerView.ViewHolder holder = null;
        holder = new MyViewHolder(LayoutInflater.from(context)
                .inflate(R.layout.item_play_way, parent,
                        false));
        return holder;
    }

    @Override
    public int getItemViewType(int position) {
        return 0;
    }

    @Override
    public void onBindViewHolder(RecyclerView.ViewHolder holder, @SuppressLint("RecyclerView") int position) {
        final PlayWay playWay = playWays.get(position);
        ((MyViewHolder) holder).tv_play_way.setText(playWay.getDesContent());
        ((MyViewHolder) holder).mswitch.setChecked(playWay.isOpen());
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener =new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                int position = (int)buttonView.getTag();
                playWays.get(position).setOpen(isChecked);
            }
        };
        ((MyViewHolder) holder).mswitch.setOnCheckedChangeListener(onCheckedChangeListener);
        ((MyViewHolder) holder).mswitch.setTag(position);
        if(position==0){
            ((MyViewHolder) holder).tv_play_way.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if(System.currentTimeMillis()-playWay.getLastTextClickedTime()<600){
                        playWay.setTextClickedNumber(playWay.getTextClickedNumber()+1);
                        if(playWay.getTextClickedNumber()>=5){
                            playWay.setTextClickedNumber(0);
                            goto72ZhangPaiWanFaContent();
                        }
                    }else{
                        playWay.setTextClickedNumber(1);
                    }
                    playWay.setLastTextClickedTime(System.currentTimeMillis());

                }
            });
        }
    }
    private void goto72ZhangPaiWanFaContent(){
        Intent in = new Intent(context, XiuGaiWenBenNeiRongActivity.class);
        in.putExtra("changeLocation",4);
        String daSeRenFangWeiBuLiuPaiContent =SharedPrefrenceUtil.getString(context,"72ZhangPaiWanFaContent","72张牌玩法");
        in.putExtra("originalText",daSeRenFangWeiBuLiuPaiContent);
        context.startActivity(in);
    }
    @Override
    public int getItemCount()
    {
        return playWays.size();
    }

    class MyViewHolder extends RecyclerView.ViewHolder
    {
        TextView tv_play_way;
        Switch mswitch;
        public MyViewHolder(View view)
        {
            super(view);
            tv_play_way = view.findViewById(R.id.tv_play_way);
            mswitch = view.findViewById(R.id.mswitch);
        }
    }
}
