package com.q.Quiz.Controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.q.Quiz.dao.ServiceLayerInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/")
public class ResultViewController {
    @Autowired
    ServiceLayerInterface service;
    @GetMapping("/result/resultView")
    public String Registration(Model model)
    {
        List<Object> returnList=new ArrayList<>();
        AtomicInteger counter = new AtomicInteger(1);
        List<Object> studentList= service.fetchResultRecord("Active");
        if(studentList != null && !studentList.isEmpty()) {
            studentList.stream().forEach(object -> {
                Object ob[] = (Object[]) object;
                HashMap<String, Object> map = new LinkedHashMap<>();
                map.put("Sid", counter.getAndIncrement());
                map.put("id", checkNull(ob[9]));
                map.put("Name", checkNull(ob[0]));
                map.put("RollNo", checkNull(ob[1]));
                map.put("MobileNo", checkNull(ob[2]));
                map.put("totalQues", checkNull(ob[3]));
                map.put("attemptQues", checkNull(ob[4]));
                map.put("correctQues", checkNull(ob[5]));
                map.put("Status", checkNull(ob[6]));
                map.put("insert_date", checkNull(ob[7]));
                map.put("insert_time", checkNull(ob[8]));
                returnList.add(map);
            });
        }
        model.addAttribute("ResultList", returnList);
        return "ResultViewPage";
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

    @GetMapping("/result/viewResult")
    public ModelAndView resultViewQuestion(@RequestParam(value = "id") String id)
    {
        ModelAndView modelAndView = new ModelAndView();
        List<Object> returnList=new ArrayList<>();
        AtomicInteger counter = new AtomicInteger(1);
        List<Object> questionViewlist= service.fetchResultRecordQuestion(id);
        if(questionViewlist != null && !questionViewlist.isEmpty()) {
            questionViewlist.stream().forEach(object -> {
                Object ob[] = (Object[]) object;
                Map<String, String> stuQList = new HashMap<>();
                try {
                    ObjectMapper objectMapper = new ObjectMapper();
                    stuQList=objectMapper.readValue(ob[0].toString(), Map.class);
                }catch (Exception e)
                {}
                List questList=service.fetchQuestionListWithName(ob[1].toString());
                if(questList !=null && !questList.isEmpty()) {
                    for (Iterator iterator = questList.iterator(); iterator.hasNext(); ) {
                        Object[] obj = (Object[]) iterator.next();
                        HashMap<String, Object> map = new LinkedHashMap<>();
                        map.put("id", counter.getAndIncrement());
                        map.put("Name", checkNull(obj[1].toString()));
                        map.put("CorrectAnswer", checkNull(obj[2].toString()));
                        if(stuQList.containsKey(checkNull(obj[0].toString())))
                        {
                            if(stuQList.get(obj[0].toString()).toString().equalsIgnoreCase(obj[2].toString()))
                            {
                                map.put("StudentAnswer", obj[2].toString());
                                map.put("Status", "Right");
                            }else {
                                map.put("StudentAnswer", stuQList.get(obj[0].toString()).toString());
                                map.put("Status", "Wrong");
                            }
                        }else {
                            map.put("StudentAnswer", "Not Attempt");
                            map.put("Status", "Wrong");
                        }
                        returnList.add(map);
                    }
                }
            });
        }
        modelAndView.addObject("ResultList", returnList);
        modelAndView.setViewName("QuestionHistory");
        return modelAndView;
    }
}
