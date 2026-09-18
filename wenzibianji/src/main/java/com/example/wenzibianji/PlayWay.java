package com.example.wenzibianji;

public class PlayWay
{
    private String desContent;
    private boolean isOpen;
    private int number;
    private int type;

    public PlayWay(int type, int number, String desContent, boolean isOpen)
    {
        this.type = type;
        this.number = number;
        this.desContent = desContent;
        this.isOpen = isOpen;
    }

    public String getDesContent()
    {
        return this.desContent;
    }

    public int getNumber()
    {
        return this.number;
    }

    public int getType()
    {
        return this.type;
    }

    public boolean isOpen()
    {
        return this.isOpen;
    }

    public void setDesContent(String paramString)
    {
        this.desContent = paramString;
    }

    public void setNumber(int paramInt)
    {
        this.number = paramInt;
    }

    public void setOpen(boolean paramBoolean)
    {
        this.isOpen = paramBoolean;
    }

    public void setType(int paramInt)
    {
        this.type = paramInt;
    }
}
