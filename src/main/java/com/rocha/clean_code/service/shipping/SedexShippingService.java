package com.rocha.clean_code.service.shipping;


import com.rocha.clean_code.ENUM.ShippingType;
import com.rocha.clean_code.interfaces.ShippingInterface;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class SedexShippingService implements ShippingInterface {

    BigDecimal shippingCost = new BigDecimal("0.3");

    @Override
    public BigDecimal calculateShipping(BigDecimal totalPrice) {
        return totalPrice.multiply(shippingCost);
    }

    @Override
    public String getTypeShipping() {
        return String.valueOf(ShippingType.SEDEX);
    }
}
