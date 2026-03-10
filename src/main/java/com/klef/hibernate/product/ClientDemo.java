package com.klef.hibernate.product;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Product.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        // INSERT OPERATION
        Transaction tx = session.beginTransaction();

        Product p = new Product();
        p.setName("Laptop");
        p.setDescription("Dell Laptop");
        p.setDate(new Date());
        p.setStatus("Available");

        session.persist(p);

        System.out.println("Product Inserted Successfully");

        tx.commit();
        session.close();

        // UPDATE OPERATION
        session = sf.openSession();
        tx = session.beginTransaction();

        int pid = 1;   // ID of the product to update

        Product prod = session.get(Product.class, pid);

        if(prod != null)
        {
            prod.setName("Gaming Laptop");
            prod.setStatus("Updated");

            session.merge(prod);

            System.out.println("Product Updated Successfully");
        }
        else
        {
            System.out.println("Product Not Found");
        }

        tx.commit();
        session.close();
        sf.close();
    }
}