package com.JP.ordermanager.config;

import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;
import java.util.HashSet;
import java.util.Set;

@ApplicationPath("/api")
public class JAXRSConfiguration extends Application {

    @Override
    public Set<Class<?>> getClasses() {
        Set<Class<?>> classes = new HashSet<>();
        classes.add(com.JP.ordermanager.resource.UserResource.class);
        classes.add(com.JP.ordermanager.resource.ItemResource.class);
        classes.add(com.JP.ordermanager.resource.OrderResource.class);
        classes.add(com.JP.ordermanager.resource.StockMovementResource.class);
        return classes;
    }
}