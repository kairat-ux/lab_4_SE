package com.example.lab4.repository;

import com.example.lab4.entity.ApplicationRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApplicationRequestRepository extends JpaRepository<ApplicationRequest, Long> {

    // Найти все необработанные заявки
    List<ApplicationRequest> findByHandledFalse();

    // Найти все обработанные заявки
    List<ApplicationRequest> findByHandledTrue();
}