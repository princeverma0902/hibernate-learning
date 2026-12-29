package com.map;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class question {

    @Id
    @Column(name="question_id")
    private int questionId;
    private String Question;

//    @OneToOne
//    @JoinColumn(name="a_id")
//    private Answer answer;

    @OneToMany(mappedBy = "Question",fetch = FetchType.EAGER,cascade = CascadeType.ALL)
    private List<Answer> answers;

    public int getQuestionId() {
        return questionId;
    }

    public void setQuestionId(int questionId) {
        this.questionId = questionId;
    }

    public String getQuestion() {
        return Question;
    }

    public void setQuestion(String question) {
        this.Question = question;
    }

    public List<Answer> getAnswers() {
        return answers;
    }

    public void setAnswers(List<Answer> answers) {
        this.answers = answers;
    }

//        public Answer getAnswer() {
//        return answer;
//    }
//
//    public void setAnswer(Answer answer) {
//        this.answer = answer;
//    }
}
