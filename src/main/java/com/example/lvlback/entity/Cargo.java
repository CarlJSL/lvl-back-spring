package com.example.lvlback.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "\"Cargo\"")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Cargo {
    
    @Id
    @Column(name = "id", length = 50)
    private String id;
    
    @Column(name = "name", nullable = false)
    private String name;
    
    @Column(name = "description")
    private String description;
    
    @Column(name = "\"createdAt\"", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @PrePersist
    protected void onCreate() {
        if (id == null) {
            id = "cargo-" + java.util.UUID.randomUUID().toString().substring(0, 8);
        }
        createdAt = LocalDateTime.now();
    }
}
