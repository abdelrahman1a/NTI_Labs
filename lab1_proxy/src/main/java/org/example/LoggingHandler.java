package org.example;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

public class LoggingHandler implements InvocationHandler {


    private final Object target;

    public LoggingHandler(Object target)
    {
        this.target = target;
    }

    @Override
    public Object invoke(Object o, Method method, Object[] args) throws Throwable {

        System.out.println("[AOP] Before method: " + method.getName());

        Object result  = method.invoke(target , args);

        System.out.println("[AOP] After method: " + method.getName());

        return result;
    }
}
