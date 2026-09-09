package com.injection;


public class App {
    public static void main(String[] args)throws Exception {
        // System.out.println("Hello World!");
        // Car car = Injector.getobject();
        Car car = Injectors.inject(Car.class);
        car.drive();
    }
}
