package com.example.wenzibianji;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.majiang.majianglibrary.SharedPrefrenceUtil;
import com.majiang.majianglibrary.XiuGaiWenBenNeiRongActivity;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class SelectPlayNumberActivity extends AppCompatActivity {

   private TextView tv_title;
   private ImageView iv_return,iv_ok,iv_cancel;
   private RecyclerView recycler_select_play_number;

   private ArrayList<PlayWay> playWays = new ArrayList<>();
   private PlayNumAdapter playNumAdapter;

   private int xuanZheZhangShuClickedNumber;
   private long xuanZheZhangShuLastClickedTime;
   @Override
   protected void onCreate(Bundle savedInstanceState) {
      super.onCreate(savedInstanceState);
      setContentView(com.majiang.majianglibrary.R.layout.select_play_number);
      iv_return = findViewById(com.majiang.majianglibrary.R.id.iv_return);
      iv_ok = findViewById(com.majiang.majianglibrary.R.id.iv_ok);
      iv_cancel = findViewById(com.majiang.majianglibrary.R.id.iv_cancel);
      tv_title = findViewById(com.majiang.majianglibrary.R.id.tv_title);
      recycler_select_play_number = findViewById(com.majiang.majianglibrary.R.id.recycler_select_play_way);
      View.OnClickListener listener = new View.OnClickListener() {
         @Override
         public void onClick(View v) {
            int id = v.getId();
            if (id == com.majiang.majianglibrary.R.id.iv_return) {
               SelectPlayNumberActivity.this.finish();
            } else if (id == com.majiang.majianglibrary.R.id.iv_cancel) {
               onCancel();
            } else if (id == com.majiang.majianglibrary.R.id.iv_ok) {
               onSave();
            }
         }
      };
      iv_return.setOnClickListener(listener);
      iv_cancel.setOnClickListener(listener);
      iv_ok.setOnClickListener(listener);
      getAllPlayWays();
      setRecyclerView();

      tv_title.setOnClickListener(new View.OnClickListener() {
         @Override
         public void onClick(View view) {
            if(System.currentTimeMillis()-xuanZheZhangShuLastClickedTime<600){
               xuanZheZhangShuClickedNumber=xuanZheZhangShuClickedNumber+1;
               if(xuanZheZhangShuClickedNumber>=5){
                  xuanZheZhangShuClickedNumber = 0;
                  gotoChangeXuanZheZhangShuContent();
               }
            }else{
               xuanZheZhangShuClickedNumber = 1;
            }
            xuanZheZhangShuLastClickedTime = System.currentTimeMillis();
         }
      });
   }
   private void setRecyclerView(){
      LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
      recycler_select_play_number.setLayoutManager(linearLayoutManager);
      playNumAdapter = new PlayNumAdapter(this,playWays);
      recycler_select_play_number.setAdapter(playNumAdapter);
   }

   private void getAllPlayWays(){
      String saved = SharedPrefrenceUtil.getString(this,"selectplayways","");
      if(saved.equals("")){
         playWays = getPlayWays();
      }else{
         getSavedData(saved);
      }

   }
   private ArrayList<PlayWay> getPlayWays(){
      ArrayList<PlayWay> playWaysData = new ArrayList<>();
       playWaysData.add(new PlayWay(1,20,"20张牌玩法",false));
       playWaysData.add(new PlayWay(2,32,"32张牌玩法",false));
       playWaysData.add(new PlayWay(3,36,"36张牌玩法",false));
       playWaysData.add(new PlayWay(4,40,"40张牌玩法",false));
       playWaysData.add(new PlayWay(5,54,"54张牌玩法",false));
       playWaysData.add(new PlayWay(6,72,"72张牌玩法",false));
       playWaysData.add(new PlayWay(7,80,"80张牌玩法",false));
       playWaysData.add(new PlayWay(8,84,"84张牌玩法",false));
       playWaysData.add(new PlayWay(9,88,"88张牌玩法",false));
       playWaysData.add(new PlayWay(10,92,"92张牌玩法",false));
       playWaysData.add(new PlayWay(11,93,"93张牌玩法",false));
       playWaysData.add(new PlayWay(12,96,"96张牌玩法",false));
       playWaysData.add(new PlayWay(13,100,"100张牌玩法",false));
       playWaysData.add(new PlayWay(14,102,"102张牌玩法",false));
       playWaysData.add(new PlayWay(15,104,"104张牌玩法",false));
       playWaysData.add(new PlayWay(16,108,"108张牌玩法",false));
       playWaysData.add(new PlayWay(17,110,"110张牌玩法",false));
       playWaysData.add(new PlayWay(18,112,"112张牌玩法",false));
       playWaysData.add(new PlayWay(19,116,"116张牌玩法",false));
       playWaysData.add(new PlayWay(20,120,"120张牌玩法",false));
       playWaysData.add(new PlayWay(21,124,"124张牌玩法",false));
       playWaysData.add(new PlayWay(22,126,"126张牌玩法",false));
       playWaysData.add(new PlayWay(23,128,"128张牌玩法",false));
       playWaysData.add(new PlayWay(24,132,"132张牌玩法",false));
       playWaysData.add(new PlayWay(25,136,"136张牌玩法",false));
       playWaysData.add(new PlayWay(26,137,"137张牌玩法",false));
       playWaysData.add(new PlayWay(27,140,"140张牌玩法",false));
       playWaysData.add(new PlayWay(28,142,"142张牌玩法",false));
       playWaysData.add(new PlayWay(29,144,"144张牌玩法",false));
       playWaysData.add(new PlayWay(30,148,"148张牌玩法",false));
       playWaysData.add(new PlayWay(31,152,"152张牌玩法",false));
       playWaysData.add(new PlayWay(32,160,"160张牌玩法",false));
       return  playWaysData;
   }
   public void onSave(){
      try {
         JSONArray jsonArray =new JSONArray();
         for(int i=0;i<playWays.size();i++){
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("type", playWays.get(i).getType());
            jsonObject.put("number", playWays.get(i).getNumber());
            jsonObject.put("desContent", playWays.get(i).getDesContent());
            jsonObject.put("isOpen", playWays.get(i).isOpen());
            jsonArray.put(jsonObject);
         }
         SharedPrefrenceUtil.saveString(this,"selectplayways",jsonArray.toString());
         Toast.makeText(this, "已生成程序", Toast.LENGTH_SHORT).show();
         finish();
      } catch (JSONException e) {
         throw new RuntimeException(e);
      }
   }
   public void onCancel(){
      try {
         JSONArray jsonArray =new JSONArray();
         for(int i=0;i<playWays.size();i++){
            playWays.get(i).setOpen(false);
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("type", playWays.get(i).getType());
             jsonObject.put("number", playWays.get(i).getNumber());

             jsonObject.put("desContent", playWays.get(i).getDesContent());
            jsonObject.put("isOpen", playWays.get(i).isOpen());
            jsonArray.put(jsonObject);
         }
         SharedPrefrenceUtil.saveString(this,"selectplayways",jsonArray.toString());
         playNumAdapter.notifyDataSetChanged();
         Toast.makeText(this, "程序已解除", Toast.LENGTH_SHORT).show();
         finish();
      } catch (JSONException e) {
         throw new RuntimeException(e);
      }
   }
   private void getSavedData(String saved){
      try {
         JSONArray jsonArray = new JSONArray(saved);
         if(jsonArray.length()==getPlayWays().size()){
            for(int i=0;i<jsonArray.length();i++){
               JSONObject jsonObject = (JSONObject) jsonArray.get(i);
               playWays.add(new PlayWay(jsonObject.getInt("type"),jsonObject.getInt("number"),jsonObject.getString("desContent"),jsonObject.getBoolean("isOpen")));
            }
         }else{
            playWays = getPlayWays();
         }

      } catch (JSONException e) {
         throw new RuntimeException(e);
      }
   }

   private void gotoChangeXuanZheZhangShuContent(){
      Intent in = new Intent(this, XiuGaiWenBenNeiRongActivity.class);
      in.putExtra("changeLocation",3);
      String daSeRenFangWeiBuLiuPaiContent =SharedPrefrenceUtil.getString(SelectPlayNumberActivity.this,"xuanZheZhangShuContent","选择张数");
      in.putExtra("originalText",daSeRenFangWeiBuLiuPaiContent);
      startActivity(in);
   }
   @Override
   public void onResume(){
      super.onResume();
   }
}
