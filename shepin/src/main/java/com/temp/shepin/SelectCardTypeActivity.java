package com.temp.shepin;

import android.os.Bundle;

import java.util.ArrayList;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class SelectCardTypeActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private SelectCardTypeAdapter adapter;
    private ArrayList<PlayWay> datas;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.select_card_type);
        ImmerseLayoutUtil.setImmerseLayout(this,findViewById(R.id.main));
        recyclerView = findViewById(R.id.recyclerView);
        getAllDatas();
        setRecyclerView();
    }

    private void setRecyclerView(){
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        recyclerView.setLayoutManager(linearLayoutManager);
        adapter = new SelectCardTypeAdapter(this,datas);
        recyclerView.setAdapter(adapter);
    }
    private void getAllDatas() {
        datas = new ArrayList<>();
        datas.add(new PlayWay(1, "清一色", false));
        datas.add(new PlayWay(2, "七对子", false));
        datas.add(new PlayWay(3, "碰碰胡", false));
        datas.add(new PlayWay(4, "大四喜", false));
        datas.add(new PlayWay(5, "大三元", false));
        datas.add(new PlayWay(6, "四杠", false));
        datas.add(new PlayWay(7, "九莲宝灯", false));
        datas.add(new PlayWay(8, "普通牌型", false));
    }
}
