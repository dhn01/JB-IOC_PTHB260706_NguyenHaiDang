package com.example.building.utils;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

public class Helper {

    public static Pageable getPageable(int pageNumber, int pageSize, String sortField, Sort.Direction direction) {
        if (pageNumber < 0) {
            pageNumber = 0;
        }
        if (pageSize < 0) {
            pageSize = 5;
        }

        if (sortField == null || sortField.isBlank()) {
            sortField = "id";
        }

        if (direction == null) {
            direction = Sort.Direction.ASC;
        }

        return PageRequest.of(pageNumber, pageSize, direction, sortField);
    }
}
