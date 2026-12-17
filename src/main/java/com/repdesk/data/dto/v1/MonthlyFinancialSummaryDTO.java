package com.repdesk.data.dto.v1;

import java.math.BigDecimal;

public class MonthlyFinancialSummaryDTO {

    private BigDecimal totalCost;
    private BigDecimal totalCharged;
    private BigDecimal totalProfit;

    public MonthlyFinancialSummaryDTO(
            BigDecimal totalCost,
            BigDecimal totalCharged,
            BigDecimal totalProfit) {

        this.totalCost = totalCost;
        this.totalCharged = totalCharged;
        this.totalProfit = totalProfit;
    }

    public BigDecimal getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(BigDecimal totalCost) {
        this.totalCost = totalCost;
    }

    public BigDecimal getTotalCharged() {
        return totalCharged;
    }

    public void setTotalCharged(BigDecimal totalCharged) {
        this.totalCharged = totalCharged;
    }

    public BigDecimal getTotalProfit() {
        return totalProfit;
    }

    public void setTotalProfit(BigDecimal totalProfit) {
        this.totalProfit = totalProfit;
    }
}