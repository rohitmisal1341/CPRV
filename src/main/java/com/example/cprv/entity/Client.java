package com.example.cprv.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "clients")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Client {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String clientName;
    
    @Column(nullable = false)
    private String companyName;
    
    @Column(nullable = false, unique = true)
    private String contactEmail;
    
    @Column(nullable = false)
    private String phone;
    
    @Column
    private String address;
    
    @Column(nullable = false)
    private Boolean status = true;
    
    @Column(updatable = false)
    private String createdAt;
    
    @Column
    private String updatedAt;
    
    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Project> projects;
}
