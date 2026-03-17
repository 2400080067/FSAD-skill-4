package com.training.di.annotation;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * Java-based Spring Configuration class.
 *
 * @Configuration  → marks this class as a Spring configuration source
 * @ComponentScan  → scans the package for @Component, @Service, etc.
 * @Bean           → explicitly defines beans for both injection styles
 *
 * Replaces applicationContext.xml for the Annotation-based approach.
 */
@Configuration
@ComponentScan(basePackages = "com.training.di.annotation")
public class AppConfig {

    /**
     * Bean 1 – Constructor Injection
     * Spring calls: new Student(studentId, name, course, year)
     */
    @Bean(name = "studentConstructorBean")
    public Student studentConstructor() {
        System.out.println("[AppConfig] Creating studentConstructorBean via Constructor Injection");
        return new Student(201, "Carol Davis", "B.Tech IT", 3);
    }

    /**
     * Bean 2 – Setter Injection
     * Spring calls no-arg constructor, then individual setters.
     * course and year are set via @Value annotations on the setter methods
     * in Student.java; studentId and name are set explicitly here.
     */
    @Bean(name = "studentSetterBean")
    public Student studentSetter() {
        System.out.println("[AppConfig] Creating studentSetterBean via Setter Injection");
        Student s = new Student();       // no-arg constructor
        s.setStudentId(202);
        s.setName("David Lee");
        // course and year are injected by Spring via @Value on the setters
        // (Spring processes @Value on @Component beans automatically;
        //  for explicit @Bean methods we call them directly here to show the flow)
        s.setCourse("MBA Tech Management");
        s.setYear(2);
        return s;
    }
}
