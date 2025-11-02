package com.vgs.salesmvp.model;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "options")
public class Option {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private BigDecimal additionalprice;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "model_id")
    private CarModel model;

    public Option(String name, BigDecimal additionalprice, CarModel model) {
        this.name = name;
        this.additionalprice = additionalprice;
        this.model = model;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getAdditionalprice() {
        return additionalprice;
    }

    public void setAdditionalprice(BigDecimal additionalprice) {
        this.additionalprice = additionalprice;
    }

    public CarModel getModel() {
        return model;
    }

    public void setModel(CarModel model) {
        this.model = model;
    }
}

