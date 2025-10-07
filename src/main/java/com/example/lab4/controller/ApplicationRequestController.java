package com.example.lab4.controller;

import com.example.lab4.entity.ApplicationRequest;
import com.example.lab4.service.ApplicationRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class ApplicationRequestController {

    private final ApplicationRequestService service;

    // Главная страница - все заявки
    @GetMapping("/")
    public String getAllRequests(Model model) {
        model.addAttribute("requests", service.getAllRequests());
        model.addAttribute("pageTitle", "All Applications");
        return "index";
    }

    // Страница необработанных заявок
    @GetMapping("/pending")
    public String getPendingRequests(Model model) {
        model.addAttribute("requests", service.getPendingRequests());
        model.addAttribute("pageTitle", "Pending Requests");
        return "index";
    }

    // Страница обработанных заявок
    @GetMapping("/processed")
    public String getProcessedRequests(Model model) {
        model.addAttribute("requests", service.getProcessedRequests());
        model.addAttribute("pageTitle", "Processed Applications");
        return "index";
    }

    // Форма добавления новой заявки
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("request", new ApplicationRequest());
        return "add-request";
    }

    // Сохранение новой заявки
    @PostMapping("/add")
    public String addRequest(@ModelAttribute ApplicationRequest request) {
        service.createRequest(request);
        return "redirect:/";
    }

    // Детальный просмотр заявки
    @GetMapping("/view/{id}")
    public String viewRequest(@PathVariable Long id, Model model) {
        ApplicationRequest request = service.getRequestById(id)
                .orElseThrow(() -> new RuntimeException("Request not found with id: " + id));

        System.out.println("Request ID: " + request.getId());
        System.out.println("User Name: " + request.getUserName());
        System.out.println("Course Name: " + request.getCourseName());
        System.out.println("Phone: " + request.getPhone());
        System.out.println("Commentary: " + request.getCommentary());
        System.out.println("Handled: " + request.isHandled());

        model.addAttribute("request", request);
        return "view-request";
    }

    // Обработать заявку (изменить handled на true)
    @PostMapping("/process/{id}")
    public String processRequest(@PathVariable Long id) {
        System.out.println("Processing request with ID: " + id);
        service.processRequest(id);
        return "redirect:/view/" + id;
    }

    // Удалить заявку
    @PostMapping("/delete/{id}")
    public String deleteRequest(@PathVariable Long id) {
        System.out.println("Deleting request with ID: " + id);
        service.deleteRequest(id);
        return "redirect:/";
    }
}