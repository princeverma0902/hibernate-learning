package com.hql;

import com.hiber.Alien;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Arrays;
import java.util.List;

public class HQLExample {
    static void main(String args[]) {
        Configuration config=new Configuration();
        config.configure("hibernate.cfg.xml");
        SessionFactory sf=config.buildSessionFactory();

        Session s= sf.openSession();

        //HQL
        //Syntax
//        String query="from Alien";
//        String query="from Alien where tech='spring'";
//        String query="from Alien where tech=:x";
        String query="from Alien as s where s.tech=:x and s.aname=:n";

//        Query q=s.createQuery(query);

        List<Alien> student=s.createQuery(query, Alien.class)
                .setParameter("x","spring")
                .setParameter("n","prince")
                .getResultList();;

//        q.setParameter("x","spring");
//        q.setParameter("n","prince");

        //single - (unique)
        //multiple-list
//        List<Alien> list=q.list();

        for(Alien a:student){
            System.out.println(a.getAname()+" : "+a.getTech());
        }

        System.out.println("-----------------------------------------------");

        Transaction trans=s.beginTransaction();
//        delete query:------
//        int q2=s.createMutationQuery("delete from Alien s where s.tech=:t")
//                .setParameter("t","Java")
//                .executeUpdate();    //execute the deletion and return the number of affected entities
//
//        System.out.println("Deleted");
//        System.out.println(q2);

        int q3=s.createMutationQuery("update Alien set tech=:c where aname=:n")
                .setParameter("c","hibernate")
                .setParameter("n","ritu")
                .executeUpdate();    //execute the query and return the number of affected records.
        System.out.println(q3+" objects updated.");

        trans.commit();

        //how to execute join query
        List<Object[]> q4=s.createSelectionQuery("select q.Question, q.questionId, a.ans from question as q INNER JOIN q.answers as a"
                ,Object[].class)
                .getResultList();

        for(Object[] arr:q4){
            System.out.println(Arrays.toString(arr));
        }

        s.close();
        sf.close();
    }
}
