package org.example.container;

import java.util.HashMap;
import java.util.Map;

public class Container {

    private final Map<Class<?>, Class<?>> containerMap =  new HashMap<>();

    public Container() {}

    public void register(Class<?> interfaceClass, Class<?> implClass) {
        containerMap.put(interfaceClass, implClass);
    }

    public <T> T getInstance(Class<T> interfaceClass) {
        return (T) containerMap.get(interfaceClass);
    }

    
}
