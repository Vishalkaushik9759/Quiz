package com.q.Quiz.Controller;

import com.q.Quiz.Bean.Student;
import com.q.Quiz.dao.ServiceLayerInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

@Controller
@RequestMapping("/")
public class StudentController {
    @Autowired
    ServiceLayerInterface service;

    @GetMapping("/student/registration")
    public String Registration(Model model)
    {
        List<Object> returnList=new ArrayList<>();
       List<Object> studentList= service.fetchStudentRecord("Active");
        if(studentList != null && !studentList.isEmpty()) {
            studentList.stream().forEach(object -> {
                Object ob[] = (Object[]) object;
                HashMap<String, Object> map = new LinkedHashMap<>();
                map.put("id", checkNull(ob[0]));
                map.put("Name", checkNull(ob[1]));
                map.put("RollNo", checkNull(ob[2]));
                map.put("MobileNo", checkNull(ob[3]));
                map.put("DOB", checkNull(ob[4]));
                map.put("Link", checkNull(ob[6]));
                if (Boolean.TRUE.equals(ob[7])) {
                    map.put("LinkFill", "Yes");
                } else {
                    map.put("LinkFill", "No");
                }
                map.put("Status", checkNull(ob[5]));
                returnList.add(map);
            });
        }
        model.addAttribute("StudentList", returnList);
        return "StudentRegistration";
    }
    @GetMapping("/student/registrationForm")
    public ModelAndView RegistrationForm()
    {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.addObject("Student", new Student());
        modelAndView.setViewName("StudentForm");
        return modelAndView;
    }

    @PostMapping("/student/addStudent")
    public ResponseEntity<String> addStudent(Student student)
    {
        //check Duplicate data
        List<Object> dupList=service.fetchStudentDataForDuplicate(student);
        if(dupList != null && !dupList.isEmpty()) {
            return new ResponseEntity<String>("Duplicate Data!", HttpStatus.OK);
        }else {
            boolean check = service.addStudentRecord(student);
            if (check) {
                return new ResponseEntity<String>("Data Saved Successfully!", HttpStatus.OK);
            } else {
                return new ResponseEntity<String>("Data Not Saved", HttpStatus.BAD_REQUEST);
            }
        }
    }
    @PostMapping("/student/deleteStudent")
    public ResponseEntity<String> deleteStudent(@RequestParam(value = "id") String id)
    {
        boolean check=service.updateStudentRecord(id);
        if(check)
        {
            return new ResponseEntity<String>("Data Removed Successfully!", HttpStatus.OK);
        }else {
            return new ResponseEntity<String>("Data Not Removed", HttpStatus.BAD_REQUEST);
        }
    }
    @GetMapping("/student/registrationFormEdit")
    public ModelAndView editStudentBefore(@RequestParam(value = "id") String id)
    {
        List<Object> data=service.fetchStudentDataForEdit(id);
        ModelAndView modelAndView = new ModelAndView();
        if(data != null && !data.isEmpty()) {
            data.stream().forEach(object -> {
                Object ob[] = (Object[]) object;
                modelAndView.addObject("id", checkNull(ob[0]));
                modelAndView.addObject("name", checkNull(ob[1]));
                modelAndView.addObject("roll_no", checkNull(ob[2]));
                modelAndView.addObject("mobile_no", checkNull(ob[3]));
                modelAndView.addObject("dob", checkNull(ob[4]));

            });
        }
        modelAndView.setViewName("StudentFormEdit");
        return modelAndView;
    }
    @PostMapping("/student/UpdateStudent")
    public ResponseEntity<String> UpdateStudent(Student student)
    {
        List<Object> dupList=service.fetchStudentDataForDuplicate(student);
        if(dupList != null && !dupList.isEmpty()) {
            return new ResponseEntity<String>("Duplicate Data!", HttpStatus.OK);
        }else {
            boolean check = service.editStudentRecord(student);
            if (check) {
                return new ResponseEntity<String>("Data Updated Successfully!", HttpStatus.OK);
            } else {
                return new ResponseEntity<String>("Data Not Updated", HttpStatus.BAD_REQUEST);
            }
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
