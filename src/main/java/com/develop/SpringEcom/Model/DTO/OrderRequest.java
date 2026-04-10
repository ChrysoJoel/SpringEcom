package com.develop.SpringEcom.Model.DTO;

import java.util.List;

public record OrderRequest(
        String customerName,
        String email,
        List<OrderItemRequest> orderItemRequest
) {
}
