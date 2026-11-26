package com.example.building.models.dto.req;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BuildingUpdateRequest {
    @NotBlank(message = "Tên tòa nhà không được để trống")
    private String buildingName;

    @NotNull(message = "Diện tích tòa nhà không được để trống")
    @Positive(message = "Diện tích tòa nhà phải lớn hơn 0")
    private Double buildingArea;

    @NotBlank(message = "Đơn vị không được để trống")
    private String areaUnit;

    @NotNull(message = "Ngày khởi công không được để trống")
    private LocalDate startDate;

    @NotNull(message = "Thời gian xây dựng không được để trống")
    @Positive(message = "Thời gian xây dựng phải lớn hơn 0")
    private Integer time;

    @NotBlank(message = "Đơn vị thời gian xây dựng không được để trống")
    private String timeUnit;

    @NotBlank(message = "Hình ảnh bản thiết kế không được để trống")
    private MultipartFile design;

    @NotBlank(message = "Nội dung xây dựng không được để trống")
    private String content;
}
