package com.q.Quiz.Controller;

import com.q.Quiz.dao.ServiceLayerInterface;
import com.q.Quiz.dao.serviceLayer;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/")
public class LoginController {
    @Autowired
    ServiceLayerInterface service;
    @GetMapping("/login")
    public String LoginAction()
    {
        return "Login";
    }
    @RequestMapping(value = "/user-validate", method = RequestMethod.POST)
    @ResponseBody
    public Object checkUserName(@RequestParam(value = "userName") String userName, @RequestParam(value = "password") String password, Model model)
    {
        service.authUser(userName,password);
        Map<String,Object> map=new HashMap<>();
        if (userName!=null && password !=null && password.equals("Sonu9520") && userName.equals("QuizTest8080"))
        {
           map.put("Status","Correct");
            return map;
        }else {
            map.put("Status","Incorrect");
            return map;
        }
    }

    @RequestMapping(value = "/loginAction", method = RequestMethod.POST)
    public ModelAndView homePage(HttpServletRequest request, HttpServletResponse response)
    {
        return new ModelAndView("redirect:/home");
    }
    @GetMapping("/home")
    public String home()
    {
        return "HomePage";
    }


}
