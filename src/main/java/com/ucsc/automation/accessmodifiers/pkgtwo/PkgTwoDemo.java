package com.ucsc.automation.accessmodifiers.pkgtwo;

import com.ucsc.automation.accessmodifiers.pkgone.PkgOneDemo;

public class PkgTwoDemo {

    public void display(){
        PkgOneDemo pkgOneDemo = new PkgOneDemo();
        System.out.println("Print from  PkgOneDemo");
        System.out.println("----------------------");

//        System.out.println("Value of x is : " + pkgOneDemo.privateX);
        System.out.println("Value of y is : " + pkgOneDemo.publicY);
//        System.out.println("Value of z is : " + pkgOneDemo.protectedZ);
//        System.out.println("Value of n is : " + pkgOneDemo.defaultN);
    }

    public static void main(String[] args) {
        new PkgTwoDemo().display();
    }
}
