package com.ucsc.automation.accessmodifiers.pkgone;

public class PkgOneDemo {

    private int privateX = 1;

    public int publicY = 2;

    protected int protectedZ = 3;

    int defaultN = 4;

    public void display(){
        System.out.println("Print from  PkgOneDemo");
        System.out.println("----------------------");
        System.out.println("Value of x is : " + privateX);
        System.out.println("Value of y is : " + publicY);
        System.out.println("Value of z is : " + protectedZ);
        System.out.println("Value of n is : " + defaultN);
    }

    public static void main(String[] args) {
        new PkgOneDemo().display();
    }
}
