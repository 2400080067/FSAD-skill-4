package com.training.di.xml;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;


public class MainXML {

    public static void main(String[] args) {

        System.out.println("=================================================================");
        System.out.println("   SKILL-4 : Spring DI  |  XML Configuration Demo               ");
        System.out.println("=================================================================\n");

       
        System.out.println(">> Loading Spring IoC Container from applicationContext.xml ...\n");
        ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        System.out.println("\n----- [1] Constructor Injection -----");
        Student studentCI = (Student) context.getBean("studentConstructor");
        System.out.println("Retrieved Bean  : " + studentCI);
        System.out.println("  Student ID    : " + studentCI.getStudentId());
        System.out.println("  Name          : " + studentCI.getName());
        System.out.println("  Course        : " + studentCI.getCourse());
        System.out.println("  Academic Year : " + studentCI.getYear());

        System.out.println("\n----- [2] Setter Injection -----");
        Student studentSI = (Student) context.getBean("studentSetter");
        System.out.println("Retrieved Bean  : " + studentSI);
        System.out.println("  Student ID    : " + studentSI.getStudentId());
        System.out.println("  Name          : " + studentSI.getName());
        System.out.println("  Course        : " + studentSI.getCourse());
        System.out.println("  Academic Year : " + studentSI.getYear());

        ((ClassPathXmlApplicationContext) context).close();

        System.out.println("\n=================================================================");
        System.out.println("   XML Configuration Demo Completed Successfully!                ");
        System.out.println("=================================================================");
    }
}
