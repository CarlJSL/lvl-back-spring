package com.example.lvlback.repository;

import com.example.lvlback.entity.Cargo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface CargoRepository extends JpaRepository<Cargo, String> {
    Optional<Cargo> findByName(String name);
    List<Cargo> findByNameContainingIgnoreCase(String name);
}
