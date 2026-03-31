package com.pactualtec.services;

import com.pactualtec.entities.Order;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {

    public double shipment(Order order) {

        double fare;

        if (order.getBasic() < 100) {
            fare = 20.00;
        } else if (order.getBasic() < 200.1){
            fare = 12.00;
        } else {
            fare = 0.0;
        }
        return fare;
    }
}
