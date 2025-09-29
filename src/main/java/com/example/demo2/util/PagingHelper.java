package com.example.demo2.util;

import java.util.Collections;
import java.util.List;

public class PagingHelper {
    public static <T> List<T> page(List<T> source, int page, int size) {
        if (size <= 0) size = 10;
        if (page <= 0) page = 1;
        int from = (page-1)*size;
        if (from >= source.size()) return Collections.emptyList();
        int to = Math.min(source.size(), from + size);
        return source.subList(from, to);
    }

    public static int totalPages(int totalItems, int size) {
        if (size <= 0) return 1;
        return (totalItems + size - 1) / size;
    }
}