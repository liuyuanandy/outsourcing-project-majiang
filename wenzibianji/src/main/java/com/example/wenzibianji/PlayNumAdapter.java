package com.example.wenzibianji;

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
                .inflate(com.majiang.majianglibrary.R.layout.item_play_way, parent,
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
        ((MyViewHolder) holder).mswitch.setTag(position);
        ((MyViewHolder) holder).mswitch.setOnCheckedChangeListener(onCheckedChangeListener);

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
            tv_play_way = view.findViewById(com.majiang.majianglibrary.R.id.tv_play_way);
            mswitch = view.findViewById(com.majiang.majianglibrary.R.id.mswitch);
        }
    }
}
