package com.example.building.models.services.impl;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.example.building.exceptions.BuildingAlreadyDoneException;
import com.example.building.exceptions.BuildingAlreadyExistException;
import com.example.building.exceptions.HttpNotFoundException;
import com.example.building.models.dto.req.BuildingCreateRequest;
import com.example.building.models.dto.req.BuildingUpdateRequest;
import com.example.building.models.dto.req.BuildingUpdateStatusRequest;
import com.example.building.models.dto.res.BuildingResponse;
import com.example.building.models.entities.Building;
import com.example.building.models.repositories.BuildingRepository;
import com.example.building.models.services.BuildingService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class BuildingServiceImpl implements BuildingService {
    private final BuildingRepository buildingRepository;
    private final Cloudinary cloudinary;

    @Override
    public Page<BuildingResponse> listBuildings(Integer page, Integer size, Integer status, String search) {
        return buildingRepository.findAllBuildings(search, status, PageRequest.of(page, size));
    }

    @Override
    public BuildingResponse createBuilding(BuildingCreateRequest buildingCreateRequest) {
        Optional<Building> existingBuilding = buildingRepository.findByBuildingName(buildingCreateRequest.getBuildingName());
        if (existingBuilding.isPresent()) {
            throw new BuildingAlreadyExistException("Tên tòa nhà đã tồn tại");
        }
        try {
            Building building = Building.builder()
                    .buildingName(buildingCreateRequest.getBuildingName())
                    .buildingArea(buildingCreateRequest.getBuildingArea())
                    .areaUnit(buildingCreateRequest.getAreaUnit())
                    .startDate(LocalDate.parse(buildingCreateRequest.getStartDate(), DateTimeFormatter.ofPattern("dd/MM/yyyy")))
                    .time(buildingCreateRequest.getTime())
                    .timeUnit(buildingCreateRequest.getTimeUnit())
                    .design(getUploadFileUrl(buildingCreateRequest.getDesign()))
                    .content(buildingCreateRequest.getContent())
                    .status(1)
                    .build();

            building = buildingRepository.save(building);
            return BuildingResponse.fromEntity(building);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public BuildingResponse updateInfoBuilding(Long buildingId, BuildingUpdateRequest buildingUpdateRequest) {
        Building building = buildingRepository.findById(buildingId)
                .orElseThrow(() -> new HttpNotFoundException("Không tìm thấy tòa nhà"));

        Optional<Building> existingBuilding = buildingRepository.findByBuildingName(buildingUpdateRequest.getBuildingName());
        if (existingBuilding.isPresent() && existingBuilding.get().getId().equals(building.getId())) {
            throw new BuildingAlreadyExistException("Đã có tòa nhà khác tên này");
        }

        try {
            building.setBuildingName(buildingUpdateRequest.getBuildingName());
            building.setBuildingArea(buildingUpdateRequest.getBuildingArea());
            building.setAreaUnit(buildingUpdateRequest.getAreaUnit());
            building.setStartDate(buildingUpdateRequest.getStartDate());
            building.setTime(buildingUpdateRequest.getTime());
            building.setTimeUnit(buildingUpdateRequest.getTimeUnit());
            building.setDesign(getUploadFileUrl(buildingUpdateRequest.getDesign()));
            building.setContent(buildingUpdateRequest.getContent());
            building = buildingRepository.save(building);

            return BuildingResponse.fromEntity(building);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public BuildingResponse updateStatusBuilding(Long buildingId, BuildingUpdateStatusRequest buildingUpdateStatusRequest) {
        Building building = buildingRepository.findById(buildingId)
                .orElseThrow(() -> new HttpNotFoundException("Không tìm thấy tòa nhà"));

        if (building.getStatus() == 2) {
            throw new BuildingAlreadyDoneException("Toà nhà đã hoàn thành.");
        }

        building.setStatus(buildingUpdateStatusRequest.getStatus());
        building = buildingRepository.save(building);
        return BuildingResponse.fromEntity(building);
    }

    private String getUploadFileUrl(MultipartFile file) throws IOException {
        String fileName = file.getOriginalFilename();
        if (fileName != null && fileName.contains(".")) {
            fileName = fileName.substring(0, fileName.lastIndexOf("."));
        }

        Map uploadParams = ObjectUtils.asMap(
                "public_id", fileName
        );

        Map uploadResult = cloudinary.uploader().upload(file.getBytes(), uploadParams);

        return uploadResult.get("url").toString();
    }
}
