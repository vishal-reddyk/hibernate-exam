package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class ClientDemo {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure();
        cfg.addAnnotatedClass(Hospital.class);

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        // Insert record
        Hospital h = new Hospital();
        h.setName("City Hospital");
        h.setDescription("General Hospital");
        h.setDate("2026-03-13");
        h.setStatus("Active");

        session.beginTransaction();
        session.save(h);
        session.getTransaction().commit();

        System.out.println("Hospital Record Inserted");

        // Fetch record by ID
        session.beginTransaction();
        Hospital h1 = session.get(Hospital.class, 1);

        System.out.println("Hospital ID: " + h1.getId());
        System.out.println("Name: " + h1.getName());
        System.out.println("Description: " + h1.getDescription());
        System.out.println("Date: " + h1.getDate());
        System.out.println("Status: " + h1.getStatus());

        session.getTransaction().commit();

        session.close();
        factory.close();
    }
}