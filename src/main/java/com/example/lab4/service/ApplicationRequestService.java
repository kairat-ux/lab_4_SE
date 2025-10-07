package com.example.lab4.service;

import com.example.lab4.entity.ApplicationRequest;
import com.example.lab4.repository.ApplicationRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ApplicationRequestService {

    private final ApplicationRequestRepository repository;

    // Получить все заявки
    public List<ApplicationRequest> getAllRequests() {
        return repository.findAll();
    }

    // Получить заявку по ID
    public Optional<ApplicationRequest> getRequestById(Long id) {
        return repository.findById(id);
    }

    // Получить необработанные заявки
    public List<ApplicationRequest> getPendingRequests() {
        return repository.findByHandledFalse();
    }

    // Получить обработанные заявки
    public List<ApplicationRequest> getProcessedRequests() {
        return repository.findByHandledTrue();
    }

    // Создать новую заявку
    @Transactional
    public ApplicationRequest createRequest(ApplicationRequest request) {
        request.setHandled(false); // Убедимся что новая заявка не обработана
        return repository.save(request);
    }

    // Обработать заявку (изменить handled на true)
    @Transactional
    public ApplicationRequest processRequest(Long id) {
        ApplicationRequest request = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found with id: " + id));
        request.setHandled(true);
        return repository.save(request);
    }

    // Удалить заявку
    @Transactional
    public void deleteRequest(Long id) {
        repository.deleteById(id);
    }
}