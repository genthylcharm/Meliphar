package com.meliphar.QuanLyKho.util;
import org.springframework.data.domain.Page;

import java.util.Map;
public class PageUtils {
    private PageUtils() {}

    public static <T> Map<String, Object> toResponse(Page<T> page) {
        return Map.of(
                "data", page.getContent(),
                "total", page.getTotalElements(),
                "page", page.getNumber(),
                "size", page.getSize()
        );
    }
}
