package com.gramtwin.gramtwin360;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class EmergencyController {

    private final EmergencyReportRepository repository;

    public EmergencyController(EmergencyReportRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/emergency")
    public String emergencyPage() {
        return "emergency";
    }

    @PostMapping("/emergency/report")
    public String submitReport(
            @RequestParam String name,
            @RequestParam String phone,
            @RequestParam String emergencyType,
            @RequestParam String location,
            @RequestParam(required = false) String description,
            RedirectAttributes redirectAttributes) {

        if (name.isBlank() || phone.isBlank()
                || emergencyType.isBlank() || location.isBlank()) {
            redirectAttributes.addFlashAttribute(
                    "error", "Please fill in all required fields.");
            return "redirect:/emergency";
        }

        EmergencyReport report = new EmergencyReport();
        report.setName(name.trim());
        report.setPhone(phone.trim());
        report.setEmergencyType(emergencyType);
        report.setLocation(location.trim());
        report.setDescription(description == null ? "" : description.trim());

        repository.save(report);

        redirectAttributes.addFlashAttribute(
                "success", "Your report has been saved successfully.");

        return "redirect:/emergency";
    }
}
