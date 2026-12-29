package com.hiber;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class Main {
    static void main()  /** throws  IOException **/ {

//        Alien a1 = new Alien();
//        a1.setAid(103);
//        a1.setAname("ritu");
//        a1.setTech("gen ai");

        Address ad=new Address();
        ad.setStreet("gali2");
        ad.setCity("Haryana");
        ad.setOpen(true);
        ad.setAddedDate(new Date());
        ad.setX(124.501);

        student s1=new student();
        s1.setId(102);
        s1.setCityname("Delhi");
        s1.setName("Gullu");

//        FileInputStream fis = new FileInputStream("src/main/java/Screenshot 2026-05-08 075011.png");
//         byte[] data=new byte[fis.available()];
//         fis.read(data);
//         ad.setImage(data);


        Configuration config=new Configuration();
        config.addAnnotatedClass(com.hiber.student.class);
        config.configure("hibernate.cfg.xml");

        SessionFactory sf=config.buildSessionFactory();

        Session session=sf.openSession();

        Transaction transaction=session.beginTransaction();
//        session.persist(a1);
        session.merge(s1);
//        Alien a1 = session.getReference(Alien.class,103);
        transaction.commit();
//        System.out.println(a1);

        session.close();
        sf.close();
    }
}
