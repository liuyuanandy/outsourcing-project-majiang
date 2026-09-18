package com.temp.shepin;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;

import java.util.ArrayList;

import androidx.recyclerview.widget.RecyclerView;

public class SelectCardTypeAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private Context context;
    private ArrayList<PlayWay> playWays;

    public SelectCardTypeAdapter(Context context, ArrayList<PlayWay> playWays) {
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
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        final PlayWay playWay = playWays.get(position);((MyViewHolder) holder).tv_card_type.setText(playWay.getDesContent());

        View.OnClickListener listener = new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                switch (view.getId()){
                    case R.id.ll_card_type:
                        if(context instanceof SelectCardTypeActivity){
                            Intent in = new Intent();
                            in.setClass(context,SelectFangweiActivity.class);
                            context.startActivity(in);
                            ((SelectCardTypeActivity)context).finish();
                        }
                        if(context instanceof SelectFangweiActivity){
                            Intent in = new Intent();
                            in.setClass(context,ShouQuanActivity.class);
                            context.startActivity(in);
                            ((SelectFangweiActivity)context).finish();
                        }

                        break;
                }
            }
        };
        ((MyViewHolder) holder).ll_card_type.setOnClickListener(listener);
    }

    @Override
    public int getItemCount()
    {
        return playWays.size();
    }

    class MyViewHolder extends RecyclerView.ViewHolder
    {
        LinearLayout ll_card_type;
        TextView tv_card_type;
        public MyViewHolder(View view)
        {
            super(view);
            ll_card_type = view.findViewById(R.id.ll_card_type);
            tv_card_type = view.findViewById(R.id.tv_card_type);
        }
    }
}
