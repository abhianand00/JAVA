package com.example.certificate.controller;

import com.example.certificate.model.Certificate;
import com.example.certificate.repository.CertificateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@Controller
public class CertificateController {

    @Autowired
    private CertificateRepository certificateRepository;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping("/generate")
    public String generateCertificate(@RequestParam String name,
                                    @RequestParam String course,
                                    @RequestParam LocalDate date,
                                    Model model) {
        
        System.out.println("Generating certificate for: " + name);
        
        // Save to database
        Certificate certificate = new Certificate(name, course, date);
        certificate = certificateRepository.save(certificate);
        
        System.out.println("Saved certificate ID: " + certificate.getId());
        System.out.println("Certificate details: " + certificate.getName() + ", " + certificate.getCourse());

        // Add to model for view
        model.addAttribute("certificate", certificate);
        
        return "certificate";
    }
}
