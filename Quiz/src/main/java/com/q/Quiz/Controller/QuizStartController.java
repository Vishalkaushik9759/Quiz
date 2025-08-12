package com.q.Quiz.Controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.q.Quiz.Bean.Student;
import com.q.Quiz.dao.ServiceLayerInterface;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.lang.reflect.Array;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

@Controller
@RequestMapping("/")
public class QuizStartController {
    @Autowired
    ServiceLayerInterface service;
    @GetMapping("/quiz/start")
    public ModelAndView RegistrationForm(@RequestParam(value = "id") String id)
    {
        List<Object> returnList=new ArrayList<>();
        ModelAndView modelAndView = new ModelAndView();
        List studentL=service.fetchDataForFillQuestion(id);
        if(studentL !=null && !studentL.isEmpty())
        {
           for(Iterator iterator=studentL.iterator();iterator.hasNext();)
           {
               Object[] obj=(Object[]) iterator.next();
               modelAndView.addObject("StudentId", obj[0].toString());
               modelAndView.addObject("Name", obj[1].toString());
               modelAndView.addObject("Mobile", obj[3].toString());
           }
           StringBuilder QuesId=new StringBuilder();
            AtomicInteger counter = new AtomicInteger(1);
            List questionList=service.fetchQuestion("Active");
            if(questionList != null && !questionList.isEmpty()) {
                questionList.stream().forEach(object -> {
                    Object ob[] = (Object[]) object;
                    HashMap<String, Object> map = new LinkedHashMap<>();
                    QuesId.append(checkNull(ob[0].toString())+",");
                    map.put("id", checkNull(ob[0]));
                    map.put("Question", "Q."+counter.getAndIncrement()+"- "+checkNull(ob[1]));
                    map.put("Type", checkNull(ob[2]));
                    String[] options=checkNull(ob[3].toString()).split("#");
                    map.put("OptionList", Arrays.asList(options));
                    returnList.add(map);
                });
            }
            modelAndView.addObject("QuestionId",QuesId.deleteCharAt(QuesId.length()-1).toString());
            modelAndView.addObject("QuestionList", returnList);
            modelAndView.setViewName("StudentQuestionForm");
        }else{
            modelAndView.addObject("QuestionList", returnList);
            modelAndView.setViewName("LinkExpire");
        }

        return modelAndView;
    }
    @PostMapping("/quiz/addQuiz")
    public ModelAndView addQuestionFormData(HttpServletRequest request)
    {
        String stu_id=null;
        HashMap<Integer,String> quesAns=new HashMap<>();
        StringBuilder quesId=new StringBuilder();
        List<String> requestParameterNames = Collections.list((Enumeration<String>) request.getParameterNames());
        if (requestParameterNames != null && !requestParameterNames.isEmpty()) {
            Collections.sort(requestParameterNames);
            Iterator it = requestParameterNames.iterator();
            while (it.hasNext()) {
                String paramName = it.next().toString();
                String paramValue = request.getParameter(paramName);
                if(paramName !=null) {
                    if (!paramName.equalsIgnoreCase("QuestionId") && !paramName.equalsIgnoreCase("StudentId") ) {
                        quesAns.put(Integer.parseInt(paramName), paramValue);
                    } else if (paramName.equalsIgnoreCase("QuestionId")) {
                        quesId.append(paramValue);
                    }
                    else if (paramName.equalsIgnoreCase("StudentId")) {
                        stu_id=paramValue;
                    }
                }
            }
        }

        List studentL=service.fetchDataForFillQuestion(stu_id);
        if(studentL !=null && !studentL.isEmpty())
        {

        }else {
            ModelAndView modelAndView = new ModelAndView();
            modelAndView.setViewName("ThankuPage");
            return modelAndView;
        }

        //fetch Question
        int attemptQus=0;
        int totalQues=0;
        int correctQues=0;
        HashMap<Integer,String> jsonArray=new HashMap<>();
        List questList=service.fetchQuestionList(quesId.toString());
        if(questList !=null && !questList.isEmpty()) {
            for (Iterator iterator = questList.iterator(); iterator.hasNext(); ) {
                Object[] obj = (Object[]) iterator.next();
                if(obj[0] != null)
                {
                    if(quesAns.containsKey(Integer.parseInt(obj[0].toString())))
                    {
                        if(quesAns.get(Integer.parseInt(obj[0].toString())).toString().equalsIgnoreCase(obj[1].toString()))
                        {
                            jsonArray.put(Integer.parseInt(obj[0].toString()),quesAns.get(Integer.parseInt(obj[0].toString())));
                            correctQues++;
                            attemptQus++;
                        }else {
                            attemptQus++;
                            jsonArray.put(Integer.parseInt(obj[0].toString()),quesAns.get(Integer.parseInt(obj[0].toString())));
                        }
                    }else {
                        jsonArray.put(Integer.parseInt(obj[0].toString()),"NA");
                    }
                    totalQues++;
                }
            }
        }
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            String json = objectMapper.writeValueAsString(jsonArray);
            int totalpasQues=totalQues/2;
            String status="";
            if(totalpasQues <= correctQues)
            {
                status="Pass";
            }else {
                status="Fail";
            }
            boolean con=service.addQuestionAnswer(stu_id,json,String.valueOf(totalQues),String.valueOf(attemptQus),String.valueOf(correctQues),status,quesId.toString());
           if(con) {
               service.updateFillQuestionRecord(stu_id);
           }
        }catch (Exception e)
        {}
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("ThankuPage");
        return modelAndView;
    }
    public String checkNull(Object value)
    {
        String returnValue="NA";
        try
        {
            if(value ==null || value.toString().equalsIgnoreCase("null"))
            {
                returnValue="NA";
            }else {
                returnValue=value.toString();
            }
        }catch (Exception e)
        {
            // e.printStackTrace();
            return "NA";
        }
        return returnValue.toString();
    }
}
