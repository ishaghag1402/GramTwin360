
package com.gramtwin.gramtwin360;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class RegistrationController {

    private final AppUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public RegistrationController(
            AppUserRepository userRepository,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public String register(
            @RequestParam String fullName,
            @RequestParam String email,
            @RequestParam(required = false, defaultValue = "") String phone,
            @RequestParam String password,
            @RequestParam String confirmPassword,
            @RequestParam(required = false, defaultValue = "false") boolean terms,
            Model model) {

        fullName = fullName.trim();
        email = email.trim().toLowerCase();

        if (fullName.length() < 2 || fullName.length() > 100) {
            model.addAttribute("error", "Please enter a valid full name.");
            return "register";
        }

        if (!email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
                || email.length() > 150) {
            model.addAttribute("error", "Please enter a valid email address.");
            return "register";
        }

        if (password.length() < 8 || password.length() > 72) {
            model.addAttribute("error",
                    "Password must be 8–72 characters long.");
            return "register";
        }

        if (!password.equals(confirmPassword)) {
            model.addAttribute("error", "Passwords do not match.");
            return "register";
        }

        if (!terms) {
            model.addAttribute("error",
                    "Please accept the terms to continue.");
            return "register";
        }

        if (userRepository.existsByEmailIgnoreCase(email)) {
            model.addAttribute("error",
                    "This email is already registered. Please sign in.");
            return "register";
        }

        AppUser user = new AppUser();
        user.setFullName(fullName);
        user.setEmail(email);
        user.setPhone(phone.trim().isEmpty() ? null : phone.trim());
        user.setPassword(passwordEncoder.encode(password));

        userRepository.save(user);

        return "redirect:/login?registered";
    }
}
