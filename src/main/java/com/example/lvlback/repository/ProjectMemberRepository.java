package com.example.lvlback.repository;

import com.example.lvlback.entity.ProjectMember;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProjectMemberRepository extends JpaRepository<ProjectMember, String> {
    
    List<ProjectMember> findByProject_Id(String projectId);
    
    List<ProjectMember> findByUser_Id(String userId);
    
    Optional<ProjectMember> findByUser_IdAndProject_Id(String userId, String projectId);
    
    boolean existsByUser_IdAndProject_Id(String userId, String projectId);
    
    void deleteByProject_Id(String projectId);
}
