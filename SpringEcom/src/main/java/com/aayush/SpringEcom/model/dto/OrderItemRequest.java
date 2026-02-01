package com.aayush.SpringEcom.model.dto;

public record OrderItemRequest(
        int productId,
        int quantity
) {
}
