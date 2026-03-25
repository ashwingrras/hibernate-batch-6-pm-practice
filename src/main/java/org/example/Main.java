package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args)
    {
        System.out.println("Hello and welcome!");
        try
        {
            SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory();
            // Open a session
            Session session = sessionFactory.openSession();
            session.beginTransaction();

            session.getTransaction().commit();
            session.close();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}