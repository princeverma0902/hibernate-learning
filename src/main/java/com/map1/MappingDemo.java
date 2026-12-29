package com.map1;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.List;

public class MappingDemo {
    static void main() {
        Configuration config=new Configuration();
        config.configure("hibernate.cfg.xml");
        SessionFactory sf=config.buildSessionFactory();

        Emp e1=new Emp();
        Emp e2=new Emp();

        e1.setEid(34);
        e1.setName("Ram");

        e2.setEid(35);
        e2.setName("Shyam");

        Project p1=new Project();
        Project p2=new Project();

        p1.setPid(12121);
        p1.setProjectName("Library management system");

        p2.setPid(14214);
        p2.setProjectName("CHATBOT");

        List<Emp> list1=new ArrayList<>();
        List<Project> list2=new ArrayList<>();

        list1.add(e1);
        list1.add(e2);

        list2.add(p1);
        list2.add(p2);

        e1.setProjects(list2);
        p2.setEmps(list1);

        Session session= sf.openSession();
        Transaction trans=session.beginTransaction();

        session.persist(e1);
        session.persist(e2);
        session.persist(p1);
        session.persist(p2);

        trans.commit();

        session.close();
        sf.close();
    }
}
