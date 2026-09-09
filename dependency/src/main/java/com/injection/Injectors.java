package com.injection;

import java.lang.reflect.Field;

/**
 * Injectors
 */
public class Injectors {

// intha questionku kana answer kila chat gpt thanthathu ithu nearya depandancy and field irutha thevai padumrathuku intha code nu soli koduthuchu 
// Program
// 1.“Create a system that uses reflection to automatically 
// instantiate and inject dependencies into 
// fields marked with @Inject at runtime.”
// Custom annotation (@Inject)
// Dependency class (e.g., Engine)
// Main class with injected field (e.g., Car)
// Injector class using reflection
// Main method to test the implementation


     public static <T> T inject(Class<T> clazz) throws Exception {

        // Create object of the main class
        T object = clazz.getDeclaredConstructor().newInstance();

        // Get all fields
        Field [] fields = clazz.getDeclaredFields();

        for (Field field : fields) {

            // Check whether field has @Inject
            if (field.isAnnotationPresent(Inject.class)) {

                // Create dependency object
                Object dependency =
                        field.getType().getDeclaredConstructor().newInstance();

                // Access private field
                field.setAccessible(true);

                // Inject dependency
                field.set(object, dependency);
            }
        }

        return object;
    }
}