package com.q.Quiz.dao;

import com.q.Quiz.Bean.Question;
import com.q.Quiz.Bean.Student;

import java.util.List;

public interface ServiceLayerInterface {
    public List<Object> authUser(String user,String pass);
    public List<Object> fetchStudentRecord(String status);
    public boolean addStudentRecord(Student student);
    public boolean updateStudentRecord(String id);
    public List<Object> fetchStudentDataForEdit(String id);
    public boolean editStudentRecord(Student student);
    public List<Object> fetchStudentDataForDuplicate(Student student);
    public List<Object> fetchQuestionRecord(String Status);
    public List<Object> fetchQuestionDataForDuplicate(Question question);
    public boolean addQuestionRecord(Question question);
    public boolean updateQuestionRecord(String id);
    public boolean updateStatus(String id);
    public List<Object> fetchResultRecordView(String Status);
    public List<Object> fetchQuestion(String Status);
    public List<Object> fetchDataForFillQuestion(String id);
    public List<Object> fetchQuestionList(String id);
    public boolean addQuestionAnswer(String stu_id,String json,String total_ques,String attempt_ques,String correct_ques,String status,String quesId);
    public boolean updateFillQuestionRecord(String id);
    public List<Object> fetchResultRecord(String Status);
    public List<Object> fetchResultRecordQuestion(String id);
    public List<Object> fetchQuestionListWithName(String id);
}
