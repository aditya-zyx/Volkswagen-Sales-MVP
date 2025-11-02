package com.vgs.salesmvp.dto;

import java.util.List;

public class ConfigurationRequest {

    private Long modelId;
    private List<Long> optionIds;

    public ConfigurationRequest(Long modelId, List<Long> optionIds) {
        this.modelId = modelId;
        this.optionIds = optionIds;
    }

    public Long getModelId() {
        return modelId;
    }
    public void setModelId(Long modelId) {
        this.modelId = modelId;
    }
    public List<Long> getOptionIds() {
        return optionIds;
    }
    public void setOptionIds(List<Long> optionIds) {
        this.optionIds = optionIds;
    }
}
