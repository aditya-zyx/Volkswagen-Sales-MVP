package com.vgs.salesmvp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class LeadRequest {

    @NotBlank
    private String customerName;
    @NotBlank
    private String email;
    @NotBlank
    private String phone;
    @NotNull
    private Long configurationId;
    private Long dealerId;
    private String source;

    public LeadRequest() {
    }

    public @NotBlank String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(@NotBlank String customerName) {
        this.customerName = customerName;
    }

    public @NotBlank String getEmail() {
        return email;
    }

    public void setEmail(@NotBlank String email) {
        this.email = email;
    }

    public @NotBlank String getPhone() {
        return phone;
    }

    public void setPhone(@NotBlank String phone) {
        this.phone = phone;
    }

    public @NotNull Long getConfigurationId() {
        return configurationId;
    }

    public void setConfigurationId(@NotNull Long configurationId) {
        this.configurationId = configurationId;
    }

    public Long getDealerId() {
        return dealerId;
    }

    public void setDealerId(Long dealerId) {
        this.dealerId = dealerId;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }
}
