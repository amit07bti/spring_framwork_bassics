package com.com.main;

import com.beans.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;


public class Main {
    public static void main(String[] args) {
        String config_loc= "com/resources/applicationContext.xml";
        ApplicationContext context=new ClassPathXmlApplicationContext(config_loc);

        Student std=(Student) context.getBean("stdId");
        std.display();
        System.out.println("-----------------------------------------------------------------");

        Student std1=(Student) context.getBean("stdId1");
        std1.display();



    }
}










//1.  spring-beans-xxx.jar
//2.  spring-core-xxx.jar
//3.  spring-context-xxx.jar
//4.  common-logging-xxx.jar
//5.  spring-expression-xxx.jar
