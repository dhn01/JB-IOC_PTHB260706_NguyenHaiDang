package com.example.building.models.dto.res;

import com.example.building.models.entities.Building;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BuildingResponse {
    private String buildingName;
    private Double buildingArea;
    private String areaUnit;
    private LocalDate startDate;
    private Integer time;
    private String timeUnit;
    private String design;
    private String content;
    private Integer status;

    public static BuildingResponse fromEntity(Building building) {
        return BuildingResponse.builder()
                .buildingName(building.getBuildingName())
                .buildingArea(building.getBuildingArea())
                .areaUnit(building.getAreaUnit())
                .startDate(building.getStartDate())
                .time(building.getTime())
                .timeUnit(building.getTimeUnit())
                .design(building.getDesign())
                .content(building.getContent())
                .status(building.getStatus())
                .build();
    }
}
