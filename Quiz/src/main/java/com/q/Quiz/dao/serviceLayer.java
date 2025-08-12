package com.q.Quiz.dao;

import com.q.Quiz.Bean.Question;
import com.q.Quiz.Bean.Student;
import com.q.Quiz.common.InsertDataTable;
import com.q.Quiz.util.CommonOperInerface;
import com.q.Quiz.util.CreateTable;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Repository
@Transactional
public class serviceLayer implements ServiceLayerInterface {
    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    DateTimeFormatter time = DateTimeFormatter.ofPattern("HH:mm:ss");
    LocalDateTime now = LocalDateTime.now();
    private static final CommonOperInerface cbt = new CreateTable();
    @Autowired
    SessionFactory connection ;
    public List<Object> authUser(String userName,String Pass) {
        List<Object> data = null;
      try
      {
          StringBuilder query=new StringBuilder();
          query.append("select * from user_account");
          data=cbt.executeAllSelectQuery(query.toString(),connection);
      }catch(Exception e)
      {
        e.printStackTrace();
      }
        return data;
    }
    public List<Object> fetchStudentRecord(String Status) {
        List<Object> data = null;
        try
        {
            StringBuilder query=new StringBuilder();
            query.append("select sa.id,sa.name,sa.roll_no,sa.mobile_no,sa.dob,sa.status,ql.link,ql.check_flag from student_account as ");
            query.append("sa left join quiz_link as ql on ql.stu_id=sa.id where sa.status='Active' order by sa.id desc ");

            data=cbt.executeAllSelectQuery(query.toString(),connection);
        }catch(Exception e)
        {
            e.printStackTrace();
        }
        return data;
    }
    public int fetchMaxId(String tableName) {
        int count = 0;
        try
        {
            StringBuilder query=new StringBuilder();
            query.append("select MAX(id) from "+tableName+" order by id desc");
            List data=cbt.executeAllSelectQuery(query.toString(),connection);
            if(data !=null)
            {
                count=Integer.parseInt(data.get(0).toString());
            }
        }catch(Exception e)
        {
            e.printStackTrace();
        }
        return count;
    }
    public List<Object> fetchStudentDataForEdit(String id) {
        List<Object> data = null;
        try
        {
            StringBuilder query=new StringBuilder();
            query.append("select id,name,roll_no,mobile_no,dob from student_account where status='Active' and id='"+id+"' order by id desc");
            data=cbt.executeAllSelectQuery(query.toString(),connection);
        }catch(Exception e)
        {
            e.printStackTrace();
        }
        return data;
    }
    public boolean addStudentRecord(Student student) {
        boolean con = false;
        try
        {
            List<InsertDataTable> insertData = new ArrayList<>();

            InsertDataTable ob = new InsertDataTable();
            ob.setColName("name");
            ob.setDataName(student.getStudent_name());
            insertData.add(ob);

            ob = new InsertDataTable();
            ob.setColName("roll_no");
            ob.setDataName(student.getRoll_no());
            insertData.add(ob);

            ob = new InsertDataTable();
            ob.setColName("mobile_no");
            ob.setDataName(student.getMobile_no());
            insertData.add(ob);

            ob = new InsertDataTable();
            ob.setColName("DOB");
            ob.setDataName(student.getStudent_dob());
            insertData.add(ob);

            ob = new InsertDataTable();
            ob.setColName("status");
            ob.setDataName("Active");
            insertData.add(ob);

            ob = new InsertDataTable();
            ob.setColName("insert_date");
            ob.setDataName(dtf.format(now));
            insertData.add(ob);

            ob = new InsertDataTable();
            ob.setColName("insert_time");
            ob.setDataName(time.format(now));
            insertData.add(ob);

            ob = new InsertDataTable();
            ob.setColName("user");
            ob.setDataName("Admin");
            insertData.add(ob);

             con=cbt.insertIntoTable(insertData,"student_account",connection);
             int maxId=fetchMaxId("student_account");

            insertData.clear();

            ob = new InsertDataTable();
            ob.setColName("stu_id");
            ob.setDataName(maxId);
            insertData.add(ob);

            ob = new InsertDataTable();
            ob.setColName("Link");
            ob.setDataName("http://localhost:9090/quiz/start?id="+maxId);
            insertData.add(ob);

            ob = new InsertDataTable();
            ob.setColName("status");
            ob.setDataName("Active");
            insertData.add(ob);

            ob = new InsertDataTable();
            ob.setColName("insert_date");
            ob.setDataName(dtf.format(now));
            insertData.add(ob);

            ob = new InsertDataTable();
            ob.setColName("insert_time");
            ob.setDataName(time.format(now));
            insertData.add(ob);

            ob = new InsertDataTable();
            ob.setColName("check_flag");
            ob.setDataName("0");
            insertData.add(ob);

            con=cbt.insertIntoTable(insertData,"quiz_link",connection);

        }catch(Exception e)
        {
            e.printStackTrace();
        }
        return con;
    }
    public boolean updateStudentRecord(String id) {
        boolean con = false;
        try
        {
            StringBuilder query=new StringBuilder();
            query.append("Update student_account set status='Inactive' where id="+id);
            con=cbt.updateIntoTable(query.toString(),connection);
        }catch(Exception e)
        {
            e.printStackTrace();
        }
        return con;
    }
    public boolean editStudentRecord(Student student) {
        boolean con = false;
        try
        {
            StringBuilder query=new StringBuilder();
            query.append("Update student_account set name='"+student.getStudent_name()+"',roll_no='"+student.getRoll_no()+"',mobile_no='"+student.getMobile_no()+"',dob='"+student.getStudent_dob()+"' where id="+student.getId());
            con=cbt.updateIntoTable(query.toString(),connection);
        }catch(Exception e)
        {
            e.printStackTrace();
        }
        return con;
    }
    public List<Object> fetchStudentDataForDuplicate(Student student) {
        List<Object> data = null;
        try
        {
            StringBuilder query=new StringBuilder();
            query.append("select id,name,roll_no,mobile_no,dob from student_account where mobile_no='"+student.getMobile_no()+"' and roll_no='"+student.getRoll_no()+"' order by id desc");
            data=cbt.executeAllSelectQuery(query.toString(),connection);
        }catch(Exception e)
        {
            e.printStackTrace();
        }
        return data;
    }
    public List<Object> fetchQuestionRecord(String Status) {
        List<Object> data = null;
        try
        {
            StringBuilder query=new StringBuilder();
            query.append("select id,question,ques_type,options,answer,status from question where status='Active' order by id desc");
            data=cbt.executeAllSelectQuery(query.toString(),connection);
        }catch(Exception e)
        {
            e.printStackTrace();
        }
        return data;
    }

    public List<Object> fetchQuestionDataForDuplicate(Question question) {
        List<Object> data = null;
        try
        {
            StringBuilder query=new StringBuilder();
            query.append("select * from question where question ='"+question.getQuestion_name()+"' order by id desc");
            data=cbt.executeAllSelectQuery(query.toString(),connection);
        }catch(Exception e)
        {
            e.printStackTrace();
        }
        return data;
    }
    public boolean addQuestionRecord(Question question) {
        boolean con = false;
        try
        {
            List<InsertDataTable> insertData = new ArrayList<>();

            InsertDataTable ob = new InsertDataTable();
            ob.setColName("question");
            ob.setDataName(question.getQuestion_name());
            insertData.add(ob);

            ob = new InsertDataTable();
            ob.setColName("ques_type");
            ob.setDataName(question.getType());
            insertData.add(ob);

            ob = new InsertDataTable();
            ob.setColName("options");
            ob.setDataName(question.getOptions1()+"#"+question.getOptions2()+"#"+question.getOptions3()+"#"+question.getOptions4());
            insertData.add(ob);

            ob = new InsertDataTable();
            ob.setColName("answer");
            ob.setDataName(question.getAnswer());
            insertData.add(ob);

            ob = new InsertDataTable();
            ob.setColName("status");
            ob.setDataName("Active");
            insertData.add(ob);

            con=cbt.insertIntoTable(insertData,"question",connection);
        }catch(Exception e)
        {
            e.printStackTrace();
        }
        return con;
    }
    public boolean updateQuestionRecord(String id) {
        boolean con = false;
        try
        {
            StringBuilder query=new StringBuilder();
            query.append("Update question set status='Inactive' where id="+id);
            con=cbt.updateIntoTable(query.toString(),connection);
        }catch(Exception e)
        {
            e.printStackTrace();
        }
        return con;
    }
    public boolean updateStatus(String id) {
        boolean con = false;
        try
        {
            StringBuilder query=new StringBuilder();
            query.append("Update  student_account set status='Inactive' where id="+id);
            con=cbt.updateIntoTable(query.toString(),connection);
        }catch(Exception e)
        {
            e.printStackTrace();
        }
        return con;
    }
    public List<Object> fetchResultRecordView(String Status) {
        List<Object> data = null;
        try
        {
            StringBuilder query=new StringBuilder();
            query.append("select sa.id,sa.name,sa.roll_no,sa.mobile_no,sa.status from result_view as rv left join student_account as sa on sa.id=rv.stu_id ");
            query.append("left join quiz_link as ql on ql.stu_id=sa.id where sa.status='Active' order by sa.id desc ");
            data=cbt.executeAllSelectQuery(query.toString(),connection);
        }catch(Exception e)
        {
            e.printStackTrace();
        }
        return data;
    }

    public List<Object> fetchQuestion(String Status) {
        List<Object> data = null;
        try
        {
            StringBuilder query=new StringBuilder();
            query.append("select id,question,ques_type,options from question where status='Active' ORDER BY RAND() limit 10 ");
            data=cbt.executeAllSelectQuery(query.toString(),connection);
        }catch(Exception e)
        {
            e.printStackTrace();
        }
        return data;
    }
    public List<Object> fetchDataForFillQuestion(String id) {
        List<Object> data = null;
        try
        {
            StringBuilder query=new StringBuilder();
            query.append("select sa.id,name,roll_no,mobile_no from student_account as sa inner join quiz_link as ql on ql.stu_id=sa.id where sa.status='Active' and sa.id='"+id+"' and ql.check_flag='0' order by sa.id desc");
            data=cbt.executeAllSelectQuery(query.toString(),connection);
        }catch(Exception e)
        {
            e.printStackTrace();
        }
        return data;
    }
    public List<Object> fetchQuestionList(String id) {
        List<Object> data = null;
        try
        {
            StringBuilder query=new StringBuilder();
            query.append("select id,answer from question where status='Active' and id in ("+id+") ");
            data=cbt.executeAllSelectQuery(query.toString(),connection);
        }catch(Exception e)
        {
            e.printStackTrace();
        }
        return data;
    }
    public boolean addQuestionAnswer(String stu_id,String json,String total_ques,String attempt_ques,String correct_ques,String status,String quesId) {
        boolean con = false;
        try
        {
            List<InsertDataTable> insertData = new ArrayList<>();

            InsertDataTable ob = new InsertDataTable();
            ob.setColName("stu_id");
            ob.setDataName(stu_id);
            insertData.add(ob);

            ob = new InsertDataTable();
            ob.setColName("question_ans_json");
            ob.setDataName(json);
            insertData.add(ob);

            ob = new InsertDataTable();
            ob.setColName("total_question");
            ob.setDataName(total_ques);
            insertData.add(ob);

            ob = new InsertDataTable();
            ob.setColName("attempt_question");
            ob.setDataName(attempt_ques);
            insertData.add(ob);

            ob = new InsertDataTable();
            ob.setColName("correct_question");
            ob.setDataName(correct_ques);
            insertData.add(ob);

            ob = new InsertDataTable();
            ob.setColName("status");
            ob.setDataName(status);
            insertData.add(ob);

            ob = new InsertDataTable();
            ob.setColName("insert_date");
            ob.setDataName(dtf.format(now));
            insertData.add(ob);

            ob = new InsertDataTable();
            ob.setColName("insert_time");
            ob.setDataName(time.format(now));
            insertData.add(ob);

            ob = new InsertDataTable();
            ob.setColName("ques_id");
            ob.setDataName(quesId);
            insertData.add(ob);

            con=cbt.insertIntoTable(insertData,"result_view",connection);
        }catch(Exception e)
        {
            e.printStackTrace();
        }
        return con;
    }
    public boolean updateFillQuestionRecord(String id) {
        boolean con = false;
        try
        {
            StringBuilder query=new StringBuilder();
            query.append("Update quiz_link set check_flag=1 where stu_id="+id);
            con=cbt.updateIntoTable(query.toString(),connection);
        }catch(Exception e)
        {
            e.printStackTrace();
        }
        return con;
    }
    public List<Object> fetchResultRecord(String Status) {
        List<Object> data = null;
        try
        {
            StringBuilder query=new StringBuilder();
            query.append("select sa.name,sa.roll_no,sa.mobile_no,rv.total_question,rv.attempt_question,rv.correct_question,rv.status,rv.insert_date,rv.insert_time,sa.id ");
            query.append("from student_account as sa inner join result_view as rv on rv.stu_id=sa.id where sa.status='Active' order by rv.id desc ");
            data=cbt.executeAllSelectQuery(query.toString(),connection);
        }catch(Exception e)
        {
            e.printStackTrace();
        }
        return data;
    }
    public List<Object> fetchResultRecordQuestion(String id) {
        List<Object> data = null;
        try
        {
            StringBuilder query=new StringBuilder();
            query.append("select question_ans_json,ques_id from result_view where stu_id='"+id+"'");
            data=cbt.executeAllSelectQuery(query.toString(),connection);
        }catch(Exception e)
        {
            e.printStackTrace();
        }
        return data;
    }
    public List<Object> fetchQuestionListWithName(String id) {
        List<Object> data = null;
        try
        {
            StringBuilder query=new StringBuilder();
            query.append("select id,question,answer from question where status='Active' and id in ("+id+") ");
            data=cbt.executeAllSelectQuery(query.toString(),connection);
        }catch(Exception e)
        {
            e.printStackTrace();
        }
        return data;
    }
}
