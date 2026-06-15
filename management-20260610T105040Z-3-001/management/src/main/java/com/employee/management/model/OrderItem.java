package com.employee.management.model;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class OrderItem {
    private Long id;
    private Product productId;
    private BigDecimal price;
    private BigDecimal subTotal;

}
