package com.example.lvlback.repository;

import com.example.lvlback.entity.Rol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface RolRepository extends JpaRepository<Rol, String> {
    Optional<Rol> findByName(String name);
}
