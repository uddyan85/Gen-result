package com.uddyan.result_app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class PageController {

    @RequestMapping("/")
    public String index(){
        return "index";
    }

    @GetMapping("/view-result")
    public String viewResult(){
        return "view_result";
    }


    @GetMapping("/user-login")
    public String loginPage(){
        return "login_page";
    }
}
