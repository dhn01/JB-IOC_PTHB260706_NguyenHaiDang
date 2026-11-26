package com.example.building.models.dto.req;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BuildingUpdateStatusRequest {
    @NotNull(message = "Trạng thái không được để trống")
    @Min(value = 0, message = "Giá trị không nhỏ hơn 0")
    @Max(value = 2, message = "Giá trị không lớn hơn 2")
    private Integer status;
}
