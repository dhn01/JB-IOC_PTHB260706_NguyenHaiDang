package com.example.building.models.repositories;

import com.example.building.models.dto.res.BuildingResponse;
import com.example.building.models.entities.Building;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BuildingRepository extends JpaRepository<Building, Long> {
    Optional<Building> findByBuildingName(String buildingName);

    @Query("""
            SELECT new com.example.building.models.dto.res.BuildingResponse(
                  b.buildingName,
                  b.buildingArea,
                  b.areaUnit,
                  b.startDate,
                  b.time,
                  b.timeUnit,
                  b.design,
                  b.content,
                  b.status
            )
            FROM Building b
            WHERE (:search IS NULL OR b.buildingName ILIKE CONCAT('%', :search, '%'))
            AND (:status IS NULL OR b.status = :status)
            """)
    Page<BuildingResponse> findAllBuildings(@Param("search") String search, @Param("status") Integer status, Pageable pageable);
}
