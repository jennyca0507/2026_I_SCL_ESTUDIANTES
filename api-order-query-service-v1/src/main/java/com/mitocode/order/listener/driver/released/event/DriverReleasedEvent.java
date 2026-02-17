package com.mitocode.order.listener.driver.released.event;

import lombok.Data;

@Data
public class DriverReleasedEvent {
    private String orderId;
    private String status;
}
