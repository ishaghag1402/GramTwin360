
package com.gramtwin.gramtwin360;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        String userName = (String) session.getAttribute("userName");

        if (userName == null) {
            return "redirect:/login";
        }

        model.addAttribute("userName", userName);
        return "dashboard";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String register() {
        return "register";
    }

    @GetMapping("/village")
    public String village() {
        return "village";
    }

    @GetMapping("/modules")
    public String modules() {
        return "modules";
    }

    @GetMapping("/map")
    public String map() {
        return "map";
    }

    @GetMapping("/assistant")
    public String assistant() {
        return "assistant";
    }

    @GetMapping("/reports")
    public String reports() {
        return "reports";
    }

    @GetMapping("/settings")
    public String settings() {
        return "settings";
    }

    @GetMapping("/agriculture")
    public String agriculture() {
        return "agriculture";
    }

    @GetMapping("/water")
    public String water() {
        return "water";
    }

    @GetMapping("/healthcare")
    public String healthcare() {
        return "healthcare";
    }

    @GetMapping("/education")
    public String education() {
        return "education";
    }

    @GetMapping("/safety")
    public String safety() {
        return "safety";
    }

    @GetMapping("/environment")
    public String environment() {
        return "environment";
    }
    
}
