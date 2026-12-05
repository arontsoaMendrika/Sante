package main.java.Controllers;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import jakarta.servlet.ServletException;
import main.java.util.SpringContextBridge;

public class SpringFrontControllerServlet extends FrontControllerServlet {

    private ConfigurableApplicationContext springContext;

    @Override
    public void init() throws ServletException {
        super.init();
        springContext = new ClassPathXmlApplicationContext("applicationContext.xml");
        SpringContextBridge.setApplicationContext(springContext);
    }

    @Override
    public void destroy() {
        if (springContext != null) {
            SpringContextBridge.clearApplicationContext(springContext);
            springContext.close();
        }
        super.destroy();
    }
}
