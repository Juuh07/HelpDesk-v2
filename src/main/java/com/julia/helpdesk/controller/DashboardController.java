package com.julia.helpdesk.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @GetMapping("/usuario/dashboard")
    public String dashboardUsuario() {
        return "usuario/dashboard";
    }
}