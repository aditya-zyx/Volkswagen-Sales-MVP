package com.vgs.salesmvp.service;

import com.vgs.salesmvp.dto.ConfigurationRequest;
import com.vgs.salesmvp.dto.PriceBreakdownResponse;
import com.vgs.salesmvp.model.CarModel;
import com.vgs.salesmvp.model.ConfigurationEntity;
import com.vgs.salesmvp.model.Option;
import com.vgs.salesmvp.repository.CarModelRepository;
import com.vgs.salesmvp.repository.ConfigurationRepository;
import com.vgs.salesmvp.repository.OptionalRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ConfiguratorService {

    private final ConfigurationRepository configurationRepository;
    private final CarModelRepository carModelRepository;
    private final OptionalRepository optionalRepository;

    public ConfiguratorService(ConfigurationRepository configurationRepository, CarModelRepository carModelRepository, OptionalRepository optionalRepository) {
        this.configurationRepository = configurationRepository;
        this.carModelRepository = carModelRepository;
        this.optionalRepository = optionalRepository;

    }
    public ConfigurationEntity createConfiguration(ConfigurationRequest request){
        CarModel model = carModelRepository.findById(request.getModelId())
                .orElseThrow(() -> new RuntimeException("Model Not Found"));

        List<Option> selectedOptions = optionalRepository.findAllById(request.getOptionIds());
        ConfigurationEntity config = new ConfigurationEntity();
        config.setModel(model);
        config.setOptions(selectedOptions);

        BigDecimal total = model.getBasePrice();
        for (Option opt : selectedOptions){
            total = total.add(opt.getAdditionalprice());

        }
        config.setTotalPrice(total);
        return configurationRepository.save(config);
    }


    public PriceBreakdownResponse getPriceBreakdown(Long configurationId){

        ConfigurationEntity config = configurationRepository.findById(configurationId)
                .orElseThrow(() -> new RuntimeException("Configuration Not Found"));

        CarModel model = config.getModel();
        List<Option> options = config.getOptions();

       BigDecimal base = model.getBasePrice();
       BigDecimal optionsTotal = BigDecimal.ZERO;

        Map<String, BigDecimal> optionPrices = new HashMap<>();
        for (Option opt : options){
            optionPrices.put(opt.getName(), opt.getAdditionalprice());
            optionsTotal = optionsTotal.add(opt.getAdditionalprice());
        }
        PriceBreakdownResponse response = new PriceBreakdownResponse();
        response.setBasePrise(base);
        response.setOptionsTotal(optionsTotal);
        response.setTotaPrice(base.add(optionsTotal));
        response.setOptionPrices(optionPrices);

        return response;

    }
}
