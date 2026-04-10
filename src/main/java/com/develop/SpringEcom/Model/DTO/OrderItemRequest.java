package com.develop.SpringEcom.Model.DTO;

public record OrderItemRequest(
        int productId,
        int quantity
) {
}
