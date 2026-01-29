package com.example.lvlback.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import java.time.LocalDateTime;

@Entity
@Table(name = "\"Project\"")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Proyecto {
    
    @Id
    @Column(name = "id", length = 50)
    private String id;
    
    @Column(name = "code", nullable = false, unique = true)
    private String code;
    
    @Column(name = "name", nullable = false)
    private String name;
    
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "icon")
    private String icon;
    
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "status", nullable = false)
    private ProjectStatus status = ProjectStatus.PLANIFICACION;
    
    @Column(name = "\"startDate\"")
    private LocalDateTime startDate;
    
    @Column(name = "\"endDate\"")
    private LocalDateTime endDate;
    
    @Column(name = "category")
    private String category;
    
    @Column(name = "\"isShared\"", nullable = false)
    private Boolean isShared = false;
    
    @Column(name = "\"createdAt\"", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "\"updatedAt\"", nullable = false)
    private LocalDateTime updatedAt;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "\"ownerId\"", nullable = false)
    private Usuario owner;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "\"companyId\"")
    private Empresa company;
    
    @PrePersist
    protected void onCreate() {
        if (id == null) {
            id = "proj-" + java.util.UUID.randomUUID().toString().substring(0, 8);
        }
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}