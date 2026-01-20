package com.caretaker.caretakerbackend.entity;

import jakarta.persistence.*;

@Entity
public class UserVerification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email;
    private boolean verified;
}
