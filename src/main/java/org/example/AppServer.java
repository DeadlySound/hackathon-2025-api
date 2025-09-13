package org.example;

import org.apache.cxf.jaxrs.JAXRSServerFactoryBean;
import org.example.config.Migration;
import org.example.config.TemplateProjectConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class AppServer {

    public static void main(String[] args) {
        Migration.main(args);
        ApplicationContext context = new AnnotationConfigApplicationContext(TemplateProjectConfig.class);
        context.getBean(JAXRSServerFactoryBean.class).create();
    }
}
