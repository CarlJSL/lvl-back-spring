package com.example.lvlback.repository;

import com.example.lvlback.entity.ProjectStatus;
import com.example.lvlback.entity.Proyecto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProyectoRepository extends JpaRepository<Proyecto, String> {
    
    List<Proyecto> findByCodeContainingIgnoreCase(String code);
    List<Proyecto> findByNameContainingIgnoreCase(String name);
    List<Proyecto> findByStatus(ProjectStatus status);
    List<Proyecto> findByCategory(String category);
    
    @Query("SELECT p FROM Proyecto p WHERE " +
           "LOWER(p.code) LIKE LOWER(CONCAT('%', :texto, '%')) OR " +
           "LOWER(p.name) LIKE LOWER(CONCAT('%', :texto, '%')) OR " +
           "LOWER(p.description) LIKE LOWER(CONCAT('%', :texto, '%')) OR " +
           "LOWER(p.category) LIKE LOWER(CONCAT('%', :texto, '%'))")
    Page<Proyecto> busquedaAvanzada(@Param("texto") String texto, Pageable pageable);

    @Query(value = "SELECT * FROM \"Project\" p WHERE " +
            "(CAST(:code AS TEXT) IS NULL OR p.code LIKE '%' || CAST(:code AS TEXT) || '%') AND " +
            "(CAST(:name AS TEXT) IS NULL OR LOWER(p.name) LIKE LOWER('%' || CAST(:name AS TEXT) || '%')) AND " +
            "(CAST(:status AS TEXT) IS NULL OR CAST(p.status AS TEXT) = CAST(:status AS TEXT)) AND " +
            "(CAST(:startDateFrom AS TIMESTAMP) IS NULL OR p.\"startDate\" >= CAST(:startDateFrom AS TIMESTAMP)) AND " +
            "(CAST(:startDateTo AS TIMESTAMP) IS NULL OR p.\"startDate\" <= CAST(:startDateTo AS TIMESTAMP)) AND " +
            "(CAST(:endDateFrom AS TIMESTAMP) IS NULL OR p.\"endDate\" >= CAST(:endDateFrom AS TIMESTAMP)) AND " +
            "(CAST(:endDateTo AS TIMESTAMP) IS NULL OR p.\"endDate\" <= CAST(:endDateTo AS TIMESTAMP)) AND " +
            "(CAST(:category AS TEXT) IS NULL OR p.category = CAST(:category AS TEXT)) AND " +
            "(CAST(:icon AS TEXT) IS NULL OR p.icon LIKE '%' || CAST(:icon AS TEXT) || '%')",
            nativeQuery = true)
    Page<Proyecto> search(
            @Param("code") String code,
            @Param("name") String name,
            @Param("status") String status,
            @Param("startDateFrom") java.time.LocalDateTime startDateFrom,
            @Param("startDateTo") java.time.LocalDateTime startDateTo,
            @Param("endDateFrom") java.time.LocalDateTime endDateFrom,
            @Param("endDateTo") java.time.LocalDateTime endDateTo,
            @Param("category") String category,
            @Param("icon") String icon,
            Pageable pageable);
    
    List<Proyecto> findByOwnerId(String ownerId);
    
    List<Proyecto> findByCompanyId(String companyId);
    
    List<Proyecto> findByIsShared(Boolean isShared);
}
