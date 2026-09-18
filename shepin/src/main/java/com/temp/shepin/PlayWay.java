package com.temp.shepin;

public class PlayWay {
   private int type;
   private String desContent;
   private boolean isOpen;

   public PlayWay(int type, String desContent, boolean isOpen){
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
}
