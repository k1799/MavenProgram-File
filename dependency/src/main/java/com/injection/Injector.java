package com.injection;

import java.lang.reflect.Field;

/**
 * Injector
 */
public class Injector {

    //Basic injector sir soli thanthathu podu irukan class la pratice panathu
    public static Car getobject()throws Exception{
        Car car = Car.class.getDeclaredConstructor().newInstance();
        Field field = Car.class.getDeclaredField("engine");
        if (field.isAnnotationPresent(Inject.class)) {
            Engine engine = Engine.class.getDeclaredConstructor().newInstance();
            field.setAccessible(true);
            field.set(car, engine);
        }
        return car;
    }

    
}