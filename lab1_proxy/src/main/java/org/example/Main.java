package org.example;

import javax.management.NotificationFilter;
import java.lang.reflect.Proxy;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // creating target object
        NotificationService target = new NotificationSeviceImpl();


        // 2. Create InvocationHandler
        LoggingHandler handler = new LoggingHandler(target);


        // creating proxy obj

        NotificationService proxy = (NotificationService) Proxy.newProxyInstance(target.getClass().getClassLoader() , target.getClass().getInterfaces() , handler);


        // calling every thing from proxy
        proxy.sendEmail("boda" , "Welcome Boda");





    }
}
