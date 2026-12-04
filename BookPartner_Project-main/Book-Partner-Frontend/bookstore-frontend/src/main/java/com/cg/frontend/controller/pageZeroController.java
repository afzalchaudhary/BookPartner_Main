package com.cg.frontend.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class pageZeroController {

    // 1. Renders templates/page0.html when opening http://localhost:8080/
    @GetMapping("/")
    public String showLandingPage(Model model) {
        model.addAttribute("pageTitle", "Book Partner Portal");
        return "page0";
    }

    // 2. Returns the team member's name when their card/button is clicked
    @GetMapping("/titles")
    @ResponseBody
    public String openTitles() {
        return "Pranali";
    }

}