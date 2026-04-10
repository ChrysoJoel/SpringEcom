package com.develop.SpringEcom.Model.DTO;

import java.time.LocalDate;
import java.util.List;

public record OrderResponse(
        String OrderId,
        String customerName,
        String email,
        String status,
        LocalDate orderDate,
        List<OrderItemResponse> orderItemResponses
) {
}
