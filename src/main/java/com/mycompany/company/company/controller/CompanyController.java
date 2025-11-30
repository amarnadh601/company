package com.mycompany.company.company.controller;

import com.mycompany.company.company.service.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/company")
@CrossOrigin(origins = "http://localhost:4200") // ✅ allow Angular app
public class CompanyController {

    @Autowired
    private CompanyService service;

    @GetMapping
    public String getCompany() {
        return service.getCompany();
    }
}
