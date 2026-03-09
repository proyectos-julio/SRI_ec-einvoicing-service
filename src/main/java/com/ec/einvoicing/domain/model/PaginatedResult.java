package com.ec.einvoicing.domain.model;

import java.util.List;

public class PaginatedResult<T> {
    private List<T> data;
    private long totalElements;
    private int totalPages;
    private int currentPage;

    public PaginatedResult(List<T> data, long totalElements, int totalPages, int currentPage) {
        this.data = data;
        this.totalElements = totalElements;
        this.totalPages = totalPages;
        this.currentPage = currentPage;
    }

    public List<T> getData() {
        return data;
    }

    public long getTotalElements() {
        return totalElements;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public int getCurrentPage() {
        return currentPage;
    }
}
