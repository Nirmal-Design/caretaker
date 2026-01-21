package com.caretaker.caretakerbackend.repository;

import com.caretaker.caretakerbackend.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
}
