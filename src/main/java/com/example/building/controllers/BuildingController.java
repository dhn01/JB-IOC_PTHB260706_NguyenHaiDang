package com.example.building.controllers;

import com.example.building.models.dto.req.BuildingCreateRequest;
import com.example.building.models.dto.req.BuildingUpdateRequest;
import com.example.building.models.dto.req.BuildingUpdateStatusRequest;
import com.example.building.models.dto.wrappers.ApiResponse;
import com.example.building.models.services.BuildingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/api/v1/buildings")
public class BuildingController {
    private final BuildingService buildingService;

    @GetMapping("")
    public ResponseEntity<?> getAllBuildings(
            @RequestParam(value = "search", defaultValue = "") String search,
            @RequestParam(value = "status", defaultValue = "") Integer status,
            @RequestParam(value = "page", defaultValue = "0") Integer page,
            @RequestParam(value = "size", defaultValue = "5") Integer size
    ) {
        return ResponseEntity.ok(
                ApiResponse.toResponse(
                        true,
                        "Get All Building",
                        buildingService.listBuildings(page, size, status, search),
                        HttpStatus.OK.value())
        );
    }

    @PostMapping("")
    public ResponseEntity<?> createBuilding(@Valid @ModelAttribute BuildingCreateRequest buildingCreateRequest) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        ApiResponse.toResponse(
                                true,
                                "Create successfully",
                                buildingService.createBuilding(buildingCreateRequest),
                                HttpStatus.CREATED.value()
                        )
                );
    }

    @PutMapping("/{buildingId}")
    public ResponseEntity<?> updateBuildingInfo(@PathVariable Long buildingId, @Valid @ModelAttribute BuildingUpdateRequest buildingUpdateRequest) {
        return ResponseEntity.ok(
                ApiResponse.toResponse(
                        true,
                        "Update successfully",
                        buildingService.updateInfoBuilding(buildingId, buildingUpdateRequest),
                        HttpStatus.OK.value()
                )
        );
    }

    @PutMapping("/{buildingId}/status")
    public ResponseEntity<?> updateBuildingStatus(@PathVariable Long buildingId, @Valid @RequestBody BuildingUpdateStatusRequest buildingUpdateStatusRequest) {
        return ResponseEntity.ok(
                ApiResponse.toResponse(
                        true,
                        "Update status successfully",
                        buildingService.updateStatusBuilding(buildingId, buildingUpdateStatusRequest),
                        HttpStatus.OK.value()
                )
        );
    }
}
