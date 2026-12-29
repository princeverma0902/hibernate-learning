package com.cascade;


import com.map.Answer;
import com.map.question;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.List;

public class cascadeExample {
    public static void main(String[] args) {

        SessionFactory sf=new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Session s=sf.openSession();
        Transaction trans=s.beginTransaction();

        question q1=new question();

        q1.setQuestionId(567);
        q1.setQuestion("What is cascading?");

        Answer a1=new Answer();
        a1.setAnswerId(23243);
        a1.setAnswer("Cascading is important concept in hibernate.");

        Answer a2=new Answer();
        a2.setAnswerId(255);
        a2.setAnswer("Second answer.");

        Answer a3=new Answer();
        a3.setAnswerId(35);
        a3.setAnswer("Third answer.");

        List<Answer> ans=new ArrayList<>();
        ans.add(a1);
        ans.add(a2);
        ans.add(a3);

        q1.setAnswers(ans);
        s.persist(q1);
        s.persist(a1);
        s.persist(a2);
        s.persist(a3);

        trans.commit();
        s.close();
        sf.close();

    }
}
