package com.example.IAM.Identity.Access.Manager.Repository;

import com.example.IAM.Identity.Access.Manager.Entity.Roles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RolesRepository extends JpaRepository<Roles, Integer> {
    Optional<Roles> findByRoles(String roles);
}
