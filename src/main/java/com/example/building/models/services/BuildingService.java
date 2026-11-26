package com.example.building.models.services;

import com.example.building.models.dto.req.BuildingCreateRequest;
import com.example.building.models.dto.req.BuildingUpdateRequest;
import com.example.building.models.dto.req.BuildingUpdateStatusRequest;
import com.example.building.models.dto.res.BuildingResponse;
import org.springframework.data.domain.Page;

public interface BuildingService {
    Page<BuildingResponse> listBuildings(Integer page, Integer size, Integer status, String search);

    BuildingResponse createBuilding(BuildingCreateRequest buildingCreateRequest);

    BuildingResponse updateInfoBuilding(Long buildingId, BuildingUpdateRequest buildingUpdateRequest);

    BuildingResponse updateStatusBuilding(Long buildingId, BuildingUpdateStatusRequest buildingUpdateStatusRequest);
}
