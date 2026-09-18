package com.temp.shepin;

import android.os.Bundle;

import java.util.ArrayList;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class SelectFangweiActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private SelectCardTypeAdapter adapter;
    private ArrayList<PlayWay> datas;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.select_fangwei);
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
        datas.add(new PlayWay(1, "东", false));
        datas.add(new PlayWay(2, "南", false));
        datas.add(new PlayWay(3, "西", false));
        datas.add(new PlayWay(4, "北", false));
        datas.add(new PlayWay(5, "自动定位", false));

    }
}
