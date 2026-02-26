package com.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainAppRep {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(ReportConfig.class);

        ReportController controller = context.getBean(ReportController.class);
        controller.generate();
    }
}