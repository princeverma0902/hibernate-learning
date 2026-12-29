package com.hiber;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Emdemo {
    static void main() {


        student s1=new student();
        s1.setId(14134);
        s1.setName("Prince Verma");
        s1.setCityname("Haryana");

        certificate c1=new certificate();
        c1.setCourse("android");
        c1.setDuration("2 months");
        s1.setCerti(c1);


        student s2=new student();
        s2.setId(1212);
        s2.setName("Paru Verma");
        s2.setCityname("Punjab");

        certificate c2=new certificate();
        c2.setCourse("hiber");
        c2.setDuration("1.5 months");
        s2.setCerti(c2);


        Configuration config=new Configuration();
        config.configure("hibernate.cfg.xml");
        SessionFactory sf=config.buildSessionFactory();
        Session session=sf.openSession();

        Transaction trans=session.beginTransaction();

        session.persist(s1);
        session.persist(s2);

        trans.commit();
        session.close();
        sf.close();
    }
}
