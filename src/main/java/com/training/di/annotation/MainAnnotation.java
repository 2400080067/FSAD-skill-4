package com.training.di.annotation;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class MainAnnotation {

    public static void main(String[] args) {

        System.out.println("=================================================================");
        System.out.println("   SKILL-4 : Spring DI  |  Annotation Configuration Demo        ");
        System.out.println("=================================================================\n");

        // ── Step 1: Load the Spring IoC Container from AppConfig.java ────────
        System.out.println(">> Loading Spring IoC Container from AppConfig.class ...\n");
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        // ── Step 2: Constructor Injection bean ───────────────────────────────
        System.out.println("\n----- [1] Constructor Injection -----");
        Student studentCI = context.getBean("studentConstructorBean", Student.class);
        System.out.println("Retrieved Bean  : " + studentCI);
        System.out.println("  Student ID    : " + studentCI.getStudentId());
        System.out.println("  Name          : " + studentCI.getName());
        System.out.println("  Course        : " + studentCI.getCourse());
        System.out.println("  Academic Year : " + studentCI.getYear());

        // ── Step 3: Setter Injection bean ────────────────────────────────────
        System.out.println("\n----- [2] Setter Injection -----");
        Student studentSI = context.getBean("studentSetterBean", Student.class);
        System.out.println("Retrieved Bean  : " + studentSI);
        System.out.println("  Student ID    : " + studentSI.getStudentId());
        System.out.println("  Name          : " + studentSI.getName());
        System.out.println("  Course        : " + studentSI.getCourse());
        System.out.println("  Academic Year : " + studentSI.getYear());

        // ── Step 4: Close context ────────────────────────────────────────────
        context.close();

        System.out.println("\n=================================================================");
        System.out.println("   Annotation Configuration Demo Completed Successfully!          ");
        System.out.println("=================================================================");
    }
}
