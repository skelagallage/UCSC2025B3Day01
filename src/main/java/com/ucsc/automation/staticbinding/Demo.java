package com.ucsc.automation.staticbinding;

class Fruit{}

class Banana extends Fruit{}

class Monkey{

    public void eat(Fruit fruit){
        System.out.println("Monkey is eating fruit...");
    }

    //method overloading
    public void eat(Banana banana){
        System.out.println("Monkey is eating banana...");
    }
}

public class Demo {
    public static void main(String[] args) {
        Fruit fruit = new Fruit();
        Banana banana = new Banana();
        Fruit fruitBanana = new Banana();

        Monkey monkey = new Monkey();
        monkey.eat(fruit);
        monkey.eat(banana);
        monkey.eat(fruitBanana);
    }
}
