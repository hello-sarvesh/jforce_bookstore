package com.jforce.bookstore.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("")
public class ApplicationController {

    public String getIndexPage(){
        return "index";
    }
}
