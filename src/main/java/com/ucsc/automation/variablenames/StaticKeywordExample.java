package com.ucsc.automation.variablenames;

public class StaticKeywordExample {

    private int x = 0;

    static int y = 0;

    public StaticKeywordExample(){
        x++;
        y++;
    }

    public int getX(){
        return x;
    }
}
