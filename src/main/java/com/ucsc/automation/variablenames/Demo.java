package com.ucsc.automation.variablenames;

public class Demo {

    public static void main(String[] args) {
        System.out.println("--- Creating object called s1 ");
        StaticKeywordExample s1 = new StaticKeywordExample();
        System.out.println("x : " + s1.getX());
        System.out.println("y : " + StaticKeywordExample.y);

        System.out.println("--- Creating object called s2 ");
        StaticKeywordExample s2 = new StaticKeywordExample();
        System.out.println("x : " + s2.getX());
        System.out.println("y : " + StaticKeywordExample.y);

        System.out.println("--- Creating object called s3 ");
        StaticKeywordExample s3 = new StaticKeywordExample();
        System.out.println("x : " + s3.getX());
        System.out.println("y : " + StaticKeywordExample.y);
    }
}
