package com.main;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.College;
import com.entity.Student;

public class Main {
    public static void main(String[] args) {

        Configuration cfg = new Configuration().configure().addAnnotatedClass(Student.class).addAnnotatedClass(College.class);
        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        
        College c1 = new College();
        c1.setName("SSVPS");
        c1.setCity("Dhule");

        
        session.save(c1);

        
        Student s1 = new Student();
        s1.setName("Bhagyashri");
        s1.setCourse("Computer");
        s1.setCollege(c1);

       
        Student s2 = new Student();
        s2.setName("Divyashri");
        s2.setCourse("Artificial Intelligence");
        s2.setCollege(c1);

        
        session.save(s1);
        session.save(s2);

        tx.commit();
        session.close();
        factory.close();

        System.out.println("Data saved successfully!");
    }
}
