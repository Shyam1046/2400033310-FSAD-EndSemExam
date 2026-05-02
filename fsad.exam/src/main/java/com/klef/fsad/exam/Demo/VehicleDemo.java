package com.klef.fsad.exam.Demo;

import com.klef.fsad.exam.Entity.VehicleEntity;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;
import java.util.Scanner;

public class VehicleDemo {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(VehicleEntity.class) // safe even without annotations
                .buildSessionFactory();

        Session session = factory.openSession();
        Scanner sc = new Scanner(System.in);

        try {

            // INSERT
            System.out.println("Enter Vehicle Name:");
            String name = sc.nextLine();

            System.out.println("Enter Status:");
            String status = sc.nextLine();

            System.out.println("Enter Description:");
            String desc = sc.nextLine();

            VehicleEntity v = new VehicleEntity(name, status, desc, new Date());

            session.beginTransaction();
            session.save(v);
            session.getTransaction().commit();

            System.out.println("Inserted with ID: " + v.getId());

            // UPDATE
            System.out.println("Enter ID to update:");
            Long id = sc.nextLong();
            sc.nextLine();

            session.beginTransaction();
            VehicleEntity existing = session.get(VehicleEntity.class, id);

            if (existing != null) {

                System.out.println("Enter new Name:");
                String newName = sc.nextLine();

                System.out.println("Enter new Status:");
                String newStatus = sc.nextLine();

                existing.setName(newName);
                existing.setStatus(newStatus);

                session.update(existing);
                session.getTransaction().commit();

                System.out.println("Updated successfully!");
            } else {
                System.out.println("Vehicle not found!");
                session.getTransaction().rollback();
            }

        } finally {
            session.close();
            factory.close();
        }
    }
}