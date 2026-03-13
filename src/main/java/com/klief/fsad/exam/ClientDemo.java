package com.klief.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.List;

public class ClientDemo {

    public static void main(String args[]) {

        SessionFactory factory =
                new Configuration().configure().buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // Insert record
        Transport t1 = new Transport("Bus","20-03-2026","Active");
        session.persist(t1);

        tx.commit();

        // HQL query with named parameter
        Query<Transport> q = session.createQuery(
                "from Transport where status=:s", Transport.class);

        q.setParameter("s","Active");

        List<Transport> list = q.list();

        for(Transport t : list)
        {
            System.out.println(t.getId()+" "+t.getName()+" "+t.getStatus());
        }

        session.close();
        factory.close();
    }
}