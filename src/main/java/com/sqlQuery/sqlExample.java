package com.sqlQuery;


import java.util.*;
import com.hiber.Alien;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.NativeQuery;

public class sqlExample {

    public static void main(String args[]) {
        SessionFactory sf=new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();

        Session s=sf.openSession();
        //SQL Query
        String q="select * from Alien";

        NativeQuery<Alien> nq=s.createNativeQuery(q,Alien.class);
        List<Alien> list=nq.getResultList();

        for(Alien value:list){
            System.out.println(value.getAid()+" : "+value.getAname());
        }


        s.close();
    }
}
