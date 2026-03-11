package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        // Insert Multiple Records
        Shipment s1 = new Shipment(101,"Electronics","2026-03-10","Shipped","Hyderabad","Delhi");
        Shipment s2 = new Shipment(102,"Mobile","2026-03-11","In Transit","Mumbai","Chennai");
        Shipment s3 = new Shipment(103,"Books","2026-03-12","Delivered","Bangalore","Kolkata");

        session.save(s1);
        session.save(s2);
        session.save(s3);

        tx.commit();

        System.out.println("Shipment records inserted successfully");

        // HQL Delete using Named Parameter
        Transaction tx2 = session.beginTransaction();

        String hql = "delete from Shipment where id = :sid";

        Query q = session.createQuery(hql);
        q.setParameter("sid",102);

        int result = q.executeUpdate();

        tx2.commit();

        System.out.println(result + " record deleted");

        session.close();
        factory.close();
    }
}