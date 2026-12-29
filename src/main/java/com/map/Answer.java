package com.map;

import jakarta.persistence.*;

@Entity
public class Answer {

    @Id
    private int answerId;
    private String ans;

//    @OneToOne(mappedBy = "answer")
    @ManyToOne
    private question Question;


    public int getAnswerId() {
        return answerId;
    }

    public question getQuestion() {
        return Question;
    }

    public void setQuestion(question question) {
        Question = question;
    }

    public void setAnswerId(int answerId) {
        this.answerId = answerId;
    }

    public String getAnswer() {
        return ans;
    }

    public void setAnswer(String answer) {
        this.ans= answer;
    }
}
