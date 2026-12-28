package com.example.IAM.Identity.Access.Manager.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Roles {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "role_id", nullable = false, unique = true)
    private Integer id;

    @Column(name = "role_name", nullable = false, unique = true)
    private String roleName;

}
