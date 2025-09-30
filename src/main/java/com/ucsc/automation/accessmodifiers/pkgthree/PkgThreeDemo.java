package com.ucsc.automation.accessmodifiers.pkgthree;

import com.ucsc.automation.accessmodifiers.pkgone.PkgOneDemo;

public class PkgThreeDemo extends PkgOneDemo {

    public void display(){
        PkgOneDemo pkgOneDemo = new PkgOneDemo();
//        System.out.println("Value of x is : " + pkgOneDemo.privateX);
        System.out.println("Value of y is : " + pkgOneDemo.publicY);
        System.out.println("Value of z is : " + protectedZ);
//        System.out.println("Value of n is : " + pkgOneDemo.defaultN);
    }
}
