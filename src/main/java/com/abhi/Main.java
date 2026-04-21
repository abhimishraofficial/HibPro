package com.abhi;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {

Student s1 = new Student();
s1.setsName("monu");
s1.setRollNO(114);
s1.setsAge(34);
        Configuration cfg = new Configuration();
        cfg.addAnnotatedClass(com.abhi.Student.class);
        cfg.configure();
        SessionFactory sf = cfg.buildSessionFactory();
        Session session  =  sf.openSession();

        Transaction transaction = session.beginTransaction();
         session.save(s1);
          transaction.commit();
        System.out.println(s1);

        }
    }
