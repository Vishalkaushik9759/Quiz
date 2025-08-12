package com.q.Quiz.Bean;


import javax.persistence.Entity;

public class Question {
    private String question_name;
    private String type;
    private String Options1;
    private String Options2;
    private String Options3;
    private String Options4;

    public String getQuestion_name() {
        return question_name;
    }

    public void setQuestion_name(String question_name) {
        this.question_name = question_name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getOptions1() {
        return Options1;
    }

    public void setOptions1(String options1) {
        Options1 = options1;
    }

    public String getOptions2() {
        return Options2;
    }

    public void setOptions2(String options2) {
        Options2 = options2;
    }

    public String getOptions3() {
        return Options3;
    }

    public void setOptions3(String options3) {
        Options3 = options3;
    }

    public String getOptions4() {
        return Options4;
    }

    public void setOptions4(String options4) {
        Options4 = options4;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    private String answer;
}
