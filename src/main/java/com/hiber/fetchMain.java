package com.hiber;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class fetchMain {
    static void main() {
        Configuration config=new Configuration();
        config.configure("hibernate.cfg.xml");

        SessionFactory sf=config.buildSessionFactory();
        Session session=sf.openSession();


        //get student id-102
        student Student=session.find(student.class,102);
        System.out.println(Student);

        Address add=session.find(Address.class,2);
        System.out.println(add.getStreet()+" : "+add.getCity());
        session.close();
        sf.close();
    }



}
