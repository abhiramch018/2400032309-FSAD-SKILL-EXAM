package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.Date;

public class ClientDemo
{
    public static void main(String[] args)
    {
        Configuration cfg = new Configuration();
        cfg.configure();

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Restaurant r = new Restaurant();
        r.setName("Food Palace");
        r.setDate(new Date());
        r.setStatus("Open");
        r.setLocation("Hyderabad");
        r.setRating(4.5);

        session.save(r);

        tx.commit();

        System.out.println("Restaurant Inserted");

        session.beginTransaction();

        String hql="update Restaurant set name=:name,status=:status where id=:id";

        Query q=session.createQuery(hql);

        q.setParameter("name","Spicy Hub");
        q.setParameter("status","Closed");
        q.setParameter("id",1);

        int result=q.executeUpdate();

        session.getTransaction().commit();

        System.out.println(result+" record updated");

        session.close();
        sf.close();
    }
}