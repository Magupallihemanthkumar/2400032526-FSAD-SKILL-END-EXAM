package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.*;

public class ClientDemo 
{
    public static void main(String[] args)   // ✅ THIS IS IMPORTANT
    {
        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        session.save(new Booking("John", new Date(), "Confirmed", 2000));
        session.save(new Booking("Alice", new Date(), "Pending", 1500));
        session.save(new Booking("Bob", new Date(), "Cancelled", 1000));

        tx.commit();

        session.beginTransaction();

        Query<Booking> q = session.createQuery("FROM Booking", Booking.class);
        List<Booking> list = q.getResultList();

        for(Booking b : list)
        {
            System.out.println(b.getId()+" "+b.getName()+" "+b.getStatus());
        }

        session.getTransaction().commit();

        session.close();
        sf.close();
    }
}