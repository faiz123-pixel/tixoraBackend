package com.learn.tixora.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.learn.tixora.entities.Role;
import com.learn.tixora.enums.UserRole;
@RepositoryRestResource(path = "roles")
public interface RoleRepository extends JpaRepository<Role, Integer> {

	Optional<Role> findByUserRole(UserRole userRole);
}
