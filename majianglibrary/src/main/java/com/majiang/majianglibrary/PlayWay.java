package com.majiang.majianglibrary;

public class PlayWay {
   private int type;
   private String desContent;
   private boolean isOpen;
   private long lastTextClickedTime;//上次点击文本的时间
   private int textClickedNumber;//文本被连续点击的次数
   public PlayWay(int type,String desContent,boolean isOpen){
      this.type = type;
      this.desContent = desContent;
      this.isOpen = isOpen;
   }
   public int getType() {
      return type;
   }

   public void setType(int type) {
      this.type = type;
   }

   public String getDesContent() {
      return desContent;
   }

   public void setDesContent(String desContent) {
      this.desContent = desContent;
   }

   public boolean isOpen() {
      return isOpen;
   }

   public void setOpen(boolean open) {
      isOpen = open;
   }

   public long getLastTextClickedTime() {
      return lastTextClickedTime;
   }

   public void setLastTextClickedTime(long lastTextClickedTime) {
      this.lastTextClickedTime = lastTextClickedTime;
   }

   public int getTextClickedNumber() {
      return textClickedNumber;
   }

   public void setTextClickedNumber(int textClickedNumber) {
      this.textClickedNumber = textClickedNumber;
   }
}
