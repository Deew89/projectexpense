package com.projectexpense.projectexpense.dto;

public class MonthlySummaryResponseDto {

    private String category;
    private Double total;

    public MonthlySummaryResponseDto() {}

    public MonthlySummaryResponseDto(String category, Double total) {
        this.category = category;
        this.total = total;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    @Override
    public String toString() {
        return "MonthlySummaryResponseDto{" +
                "category='" + category + '\'' +
                ", total=" + total +
                '}';
    }
}
