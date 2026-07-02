package com.rocha.clean_code.interfaces;

import com.rocha.clean_code.ENUM.ShippingType;

import java.math.BigDecimal;

public interface ShippingInterface {
    public BigDecimal calculateShipping(BigDecimal totalPrice);
    public ShippingType getTypeShipping();
}
