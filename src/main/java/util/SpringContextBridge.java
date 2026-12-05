package main.java.util;

import org.springframework.context.ApplicationContext;

public final class SpringContextBridge {

    private static volatile ApplicationContext applicationContext;

    private SpringContextBridge() {
    }

    public static void setApplicationContext(ApplicationContext context) {
        applicationContext = context;
    }

    public static void clearApplicationContext(ApplicationContext context) {
        if (applicationContext == context) {
            applicationContext = null;
        }
    }

    public static <T> T getBean(Class<T> beanType) {
        ApplicationContext context = applicationContext;
        if (context == null) {
            throw new IllegalStateException("Le contexte Spring n'est pas initialisé");
        }
        return context.getBean(beanType);
    }
}
