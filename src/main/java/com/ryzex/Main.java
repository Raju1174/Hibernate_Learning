package com.ryzex;

import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {

        Student student = new Student();
        student.setRollNo(1);
        student.setName("Raju");
        student.setMarks(69);

        Configuration configuration = new Configuration();
        configuration.addAnnotatedClass(com.ryzex.Student.class);
        configuration.configure();



    }
}