package com.example.it201ss3.controller;

import com.example.it201ss3.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.ArrayList;
import java.util.List;

@Controller
public class EmployeeController {

    @GetMapping("/employees")
    public String showEmployeeList(Model model) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1, "Nguyen Van A", "Đào tạo", 12000));
        employees.add(new Employee(2, "Tran Thi B", "Đào tạo", 8000));
        employees.add(new Employee(3, "Le Van C", "Đào tạo", 15000));

        model.addAttribute("employees", employees);
        return "employee-list";
    }
}