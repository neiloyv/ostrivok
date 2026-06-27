package com.ostrovok.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {

    @GetMapping("/admin")
    public String adminDashboardPage() {
        return "admin/dashboard";
    }

    @GetMapping("/admin/teachers")
    public String adminTeachersPage() {
        return "admin/teachers";
    }

    @GetMapping("/admin/orders")
    public String adminOrdersPage() {
        return "admin/orders";
    }
}
