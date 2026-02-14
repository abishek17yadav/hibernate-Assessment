package com.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Properties;

public class App {

    public static void main(String[] args) {

        Configuration configuration = new Configuration();
        Properties properties = new Properties();

        configuration.configure("hibernate.cfg.xml");

        SessionFactory sessionFactory = configuration.buildSessionFactory();

        /* ---------- CREATE ---------- */
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();

        Product product = new Product(
                "Phone",
                "Android Smartphone",
                "Electronics",
                25,
                20000,
                "SKU101",
                true
        );

        session.save(product);
        tx.commit();
        session.close();

        System.out.println("Product Inserted");

        /* ---------- READ ---------- */
        session = sessionFactory.openSession();
        Product p = session.get(Product.class, product.getId());
        System.out.println("Product Name: " + p.getName());
        session.close();

        /* ---------- UPDATE ---------- */
        session = sessionFactory.openSession();
        tx = session.beginTransaction();

        p.setPrice(18000);
        session.update(p);

        tx.commit();
        session.close();

        System.out.println("Product Updated");

        /* ---------- DELETE ---------- */
        session = sessionFactory.openSession();
        tx = session.beginTransaction();

        session.delete(p);

        tx.commit();
        session.close();

        System.out.println("Product Deleted");

        sessionFactory.close();
    }
}
