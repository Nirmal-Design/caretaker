package com.caretaker.caretakerbackend.repository;

import com.caretaker.caretakerbackend.entity.UserVerification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserVerificationRepository extends JpaRepository<UserVerification, Long> {
}
