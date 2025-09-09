package com.nithin.sellmycar.controller;

import org.springframework.web.bind.annotation.*;

import com.nithin.sellmycar.model.Jobpost;
import com.nithin.sellmycar.service.JobService;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

@Controller
public class HomeController {
    @Autowired
    private JobService service;

    @GetMapping({ "/", "/home" })
    public String homePage() {
        return "homepage";
    }

    @GetMapping("/addjob")
    public String addJob() {
        return "addjob";
    }

    @PostMapping("/handleform")
    public String handleForm(Jobpost jobPost, Model model) {

        service.addJob(jobPost);

        model.addAttribute("jobPost", jobPost);

        return "success";
    }

    @GetMapping("/viewalljobs")
    public String viewAllJobs(Model model) {

        List<Jobpost> jobs = service.getAllJobs();
        model.addAttribute("jobPosts", jobs);

        return "viewalljobs";
    }

}
