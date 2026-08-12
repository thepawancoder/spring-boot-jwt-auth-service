package com.pawanjha.auth.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class DashboardController {

    @GetMapping("/dash")
    public String dashboard(){
        return "Admin Accessed successfully";
    }
}
