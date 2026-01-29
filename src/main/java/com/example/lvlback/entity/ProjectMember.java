package com.example.lvlback.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "\"ProjectMember\"")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProjectMember {
    
    @Id
    @Column(name = "id", length = 50)
    private String id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "\"userId\"", nullable = false)
    private Usuario user;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "\"projectId\"", nullable = false)
    private Proyecto project;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "\"cargoId\"")
    private Cargo cargo;
    
    @Column(name = "\"joinedAt\"", nullable = false)
    private LocalDateTime joinedAt;
    
    @PrePersist
    protected void onCreate() {
        if (id == null) {
            id = "pm-" + java.util.UUID.randomUUID().toString().substring(0, 8);
        }
        joinedAt = LocalDateTime.now();
    }
}
