package com.bookloop.bookloop_api.repositories;

import com.bookloop.bookloop_api.entitis.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
}
