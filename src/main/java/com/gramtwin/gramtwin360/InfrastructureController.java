package com.gramtwin.gramtwin360;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class InfrastructureController {

    private final InfrastructureReportRepository repository;

    public InfrastructureController(InfrastructureReportRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/infrastructure")
    public String infrastructurePage(Model model) {
        model.addAttribute("reportCount", repository.count());
        return "infrastructure";
    }

    @PostMapping("/infrastructure/report")
    public String submitReport(
            @RequestParam String reporterName,
            @RequestParam String contact,
            @RequestParam String category,
            @RequestParam String priority,
            @RequestParam String location,
            @RequestParam(required = false) String description,
            RedirectAttributes redirectAttributes) {

        if (reporterName.isBlank() || contact.isBlank()
                || category.isBlank() || priority.isBlank()
                || location.isBlank()) {
            redirectAttributes.addFlashAttribute(
                    "error", "Please complete all required fields.");
            return "redirect:/infrastructure#report";
        }

        InfrastructureReport report = new InfrastructureReport();
        report.setReporterName(reporterName.trim());
        report.setContact(contact.trim());
        report.setCategory(category);
        report.setPriority(priority);
        report.setLocation(location.trim());
        report.setDescription(
                description == null ? "" : description.trim());

        repository.save(report);

        redirectAttributes.addFlashAttribute(
                "success", "Infrastructure issue saved successfully.");

        return "redirect:/infrastructure#report";
    }
}