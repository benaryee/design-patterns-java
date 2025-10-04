package dev.jade.patterns.factory.person;


public class APerson implements Person{


    @Override
    public void appearance() {
        System.out.println(
                "<appearance> Muks </appearance>"
        );
        onProvoke();
    }

    @Override
    public void onProvoke() {
        System.out.println("Provoked! But calm ");
    }
}
