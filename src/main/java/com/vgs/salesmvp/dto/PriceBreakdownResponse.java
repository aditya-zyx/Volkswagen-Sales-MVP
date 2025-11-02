package com.vgs.salesmvp.dto;

import java.math.BigDecimal;
import java.util.Map;

public class PriceBreakdownResponse {

    private BigDecimal basePrise;
    private BigDecimal optionsTotal;
    private BigDecimal totaPrice;

    private Map<String, BigDecimal> optionPrices;

    public PriceBreakdownResponse() {
    }

    public BigDecimal getBasePrise() {
        return basePrise;
    }
    public void setBasePrise(BigDecimal basePrise) {
        this.basePrise = basePrise;
    }
    public BigDecimal getOptionsTotal() {
        return optionsTotal;
    }
    public void setOptionsTotal(BigDecimal optionsTotal) {
        this.optionsTotal = optionsTotal;
    }
    public BigDecimal getTotaPrice() {
        return totaPrice;
    }
    public void setTotaPrice(BigDecimal totaPrice) {
        this.totaPrice = totaPrice;
    }
    public Map<String, BigDecimal> getOptionPrices() {
        return optionPrices;
    }
    public void setOptionPrices(Map<String, BigDecimal> optionPrices) {
        this.optionPrices = optionPrices;
    }
}
