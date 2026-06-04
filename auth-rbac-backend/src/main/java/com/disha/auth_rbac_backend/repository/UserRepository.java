package com.disha.auth_rbac_backend.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.disha.auth_rbac_backend.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}