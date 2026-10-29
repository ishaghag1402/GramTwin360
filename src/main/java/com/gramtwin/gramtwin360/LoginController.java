package com.gramtwin.gramtwin360;

import jakarta.servlet.http.HttpServletRequest;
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
            HttpServletRequest request) {

        if (email == null || email.isBlank()
                || password == null || password.isBlank()) {
            return "redirect:/login?error";
        }

        String cleanEmail = email.trim().toLowerCase();

        AppUser user = userRepository
                .findByEmail(cleanEmail)
                .orElse(null);

        if (user == null
                || user.getPassword() == null
                || !passwordEncoder.matches(
                        password, user.getPassword())) {
            return "redirect:/login?error";
        }

        // Create a fresh session after successful verification.
        HttpSession oldSession = request.getSession(false);

        if (oldSession != null) {
            oldSession.invalidate();
        }

        HttpSession session = request.getSession(true);
        session.setAttribute("loggedInUserId", user.getId());
        session.setAttribute("userName", user.getFullName());

        return "redirect:/dashboard";
    }

    @GetMapping("/logout")
    public String logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);

        if (session != null) {
            session.invalidate();
        }

        return "redirect:/login?logout";
    }
}