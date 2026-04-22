package com.abhi;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {
        Alien a1 = new Alien();
        a1.setAid(101);
        a1.setAname("prashant");
        a1.setTech("Java");


        SessionFactory sf = new  Configuration()
                .addAnnotatedClass(com.abhi.Alien.class)
                .configure()
                .buildSessionFactory();    // cfg.buildSessionFactory();
        Session session  =  sf.openSession();

        Transaction transaction = session.beginTransaction();
         session.persist(a1);
          transaction.commit();




          session.close();
          sf.close();
        System.out.println(a1);

        }
    }
