package com.example.lab4.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "application_requests")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplicationRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String userName;

    @Column(nullable = false)
    private String courseName;

    @Column(length = 1000)
    private String commentary;

    @Column(nullable = false)
    private String phone;

    @Column(nullable = false)
    private boolean handled = false;  // По умолчанию false (не обработана)
}