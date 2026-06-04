package com.kunaltrading.beverages.model;

import lombok.*;
import java.io.Serializable;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
// Serializable needed because it's stored in HTTP session
public class CartItem implements Serializable {

    private Long productId;
    private String productName;
    private Double pricePerUnit;
    private Integer quantity;

    public Double getSubtotal() {
        return pricePerUnit * quantity;
    }
}