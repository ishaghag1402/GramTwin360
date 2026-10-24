
package com.gramtwin.gramtwin360;

import jakarta.servlet.http.HttpSession;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    private final AppUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public LoginController(
            AppUserRepository userRepository,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public String login(
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            HttpSession session) {

        System.out.println("LOGIN CONTROLLER REACHED");

        String cleanEmail = email.trim().toLowerCase();

        AppUser user = userRepository
                .findByEmail(cleanEmail)
                .orElse(null);

        if (user == null) {
            System.out.println("LOGIN FAILED: EMAIL NOT FOUND");
            return "redirect:/login?error";
        }

        if (!passwordEncoder.matches(password, user.getPassword())) {
            System.out.println("LOGIN FAILED: PASSWORD DOES NOT MATCH");
            return "redirect:/login?error";
        }

        session.setAttribute("loggedInUserId", user.getId());
        session.setAttribute("userName", user.getFullName());

        System.out.println("LOGIN SUCCESSFUL");
        return "redirect:/dashboard";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login?logout";
    }
}
