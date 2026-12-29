package com.map;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.List;

public class MapDemo {
    static void main() {

//        question q1=new question();
//        q1.setQuestionId(1212);
//        q1.setQuestion("What is java?");
//
//        Answer a1=new Answer();
//        a1.setAnswerId(343);
//        a1.setAnswer("Java is programming language.");
//        a1.setQuestion(q1);
//
//        Answer a2=new Answer();
//        a2.setAnswerId(33);
//        a2.setAnswer("Java is used for creating softwares.");
//        a2.setQuestion(q1);
//
//        Answer a3=new Answer();
//        a3.setAnswerId(363);
//        a3.setAnswer("Java has different type of frameworks.");
//        a3.setQuestion(q1);
//
//
//        List<Answer> list=new ArrayList<>();
//        list.add(a1);
//        list.add(a2);
//        list.add(a3);
//
//        q1.setAnswers(list);




//        Answer a2=new Answer();
//        a2.setAnswerId(344);
//        a2.setAnswer("API to work with objects in java.");
//
//
//        question q2=new question();
//        q2.setQuestionId(242);
//        q2.setQuestion("What is collection framework?");
//        q2.setAnswer(a2);
//        a2.setQuestion(q2);


        Configuration config=new Configuration();
        config.configure("hibernate.cfg.xml");

        SessionFactory sf=config.buildSessionFactory();
        Session session=sf.openSession();

        Transaction trans=session.beginTransaction();

//        session.persist(q1);
//        session.persist(a1);
//        session.persist(a2);
//        session.persist(a3);

        trans.commit();


        //fetch
        question q=(question) session.find(question.class,1212);

        //lazy loading

        System.out.println(q.getQuestionId());
        System.out.println(q.getQuestion());

//        System.out.println(q.getQuestion());
//
//        for(Answer a:q.getAnswers()){
//            System.out.println(a.getAnswer());
//        }

        //fetch
//        question ques=session.find(question.class,242);
//        System.out.println(ques.getQuestion());

        session.close();
        sf.close();
    }
}
