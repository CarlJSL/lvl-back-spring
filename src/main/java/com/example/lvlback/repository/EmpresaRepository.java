package com.example.lvlback.repository;

import com.example.lvlback.entity.Empresa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface EmpresaRepository extends JpaRepository<Empresa, String> {
    Optional<Empresa> findByName(String name);
    List<Empresa> findByNameContainingIgnoreCase(String name);
}
