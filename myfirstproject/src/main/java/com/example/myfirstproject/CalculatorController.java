package com.example.myfirstproject;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CalculatorController {

    @GetMapping("/")
    public String showPage() {
        return "index";
    }

    @PostMapping("/yashas")
    public String calculate(
            @RequestParam int a,
            @RequestParam int b,
            Model model) {

        Calculator calculator = new Calculator();
        int result = calculator.add(a, b);

        model.addAttribute("result", result);

        return "index";
    }
}