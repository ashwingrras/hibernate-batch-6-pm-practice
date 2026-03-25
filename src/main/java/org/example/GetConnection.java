package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class GetConnection {
    private GetConnection(){} // because i dont want its object outside
    public static Session receiveSession()
    {
        SessionFactory sessionFactory = null;
        Session session = null;
        try
        {
            sessionFactory = new Configuration().configure().buildSessionFactory();
            session = sessionFactory.openSession();
            session.beginTransaction();
//            session.getTransaction().commit();
//            session.close();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        return session;
    }
}
