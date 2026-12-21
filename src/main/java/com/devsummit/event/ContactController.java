package com.devsummit.event;

import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ContactController {

    @PostMapping("/contact")
    public Map<String, String> handleContactSubmission(@RequestBody ContactForm form) {
        System.out.println("========================================");
        System.out.println("New Event Inquiry Received!");
        System.out.println("Name    : " + form.getName());
        System.out.println("Email   : " + form.getEmail());
        System.out.println("Message : " + form.getMessage());
        System.out.println("========================================");

        Map<String, String> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "Thanks, " + form.getName() + "! Your inquiry for DevSummit 2026 has been received.");
        return response;
    }
}
