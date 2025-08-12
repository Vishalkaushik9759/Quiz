package com.q.Quiz.Controller;

import com.q.Quiz.Bean.Question;
import com.q.Quiz.dao.ServiceLayerInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Controller
@RequestMapping("/")
public class QuestionController {
    @Autowired
    ServiceLayerInterface service;
    @GetMapping("/question/beforeQuestion")
    public String Registration(Model model)
    {
        List<Object> returnList=new ArrayList<>();
        List<Object> studentList= service.fetchQuestionRecord("Active");
        if(studentList != null && !studentList.isEmpty()) {
            studentList.stream().forEach(object -> {
                Object ob[] = (Object[]) object;
                HashMap<String, Object> map = new LinkedHashMap<>();
                map.put("id", checkNull(ob[0]));
                map.put("Question", checkNull(ob[1]));
                map.put("Type", checkNull(ob[2]));
                map.put("Options", checkNull(ob[3]));
                map.put("Answer", checkNull(ob[4]));
                map.put("Status", checkNull(ob[5]));
                returnList.add(map);
            });
        }
        model.addAttribute("questionList", returnList);
        return "QuestionHomePage";
    }
    @GetMapping("/question/questionForm")
    public ModelAndView RegistrationForm()
    {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.addObject("Student", new Question());
        modelAndView.setViewName("QuestionForm");
        return modelAndView;
    }

    @PostMapping("/question/addQuestion")
    public ResponseEntity<String> addQuestion(Question question)
    {
        //check Duplicate data
        List<Object> dupList=service.fetchQuestionDataForDuplicate(question);
        if(dupList != null && !dupList.isEmpty()) {
            return new ResponseEntity<String>("Duplicate Data!", HttpStatus.OK);
        }else {
            boolean check = service.addQuestionRecord(question);
            if (check) {
                return new ResponseEntity<String>("Data Saved Successfully!", HttpStatus.OK);
            } else {
                return new ResponseEntity<String>("Data Not Saved", HttpStatus.BAD_REQUEST);
            }
        }
    }
    @PostMapping("/question/deleteQuestion")
    public ResponseEntity<String> deleteStudent(@RequestParam(value = "id") String id)
    {
        boolean check=service.updateQuestionRecord(id);
        if(check)
        {
            return new ResponseEntity<String>("Data Removed Successfully!", HttpStatus.OK);
        }else {
            return new ResponseEntity<String>("Data Not Removed", HttpStatus.BAD_REQUEST);
        }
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
