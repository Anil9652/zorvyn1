package com.zorvyn.finance.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "stocks")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Stock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Stock symbol cannot be blank")
    @Column(nullable = false)
    private String symbol;

    @NotBlank(message = "Company name cannot be blank")
    @Column(nullable = false)
    private String companyName;

    @NotNull(message = "Quantity cannot be null")
    @DecimalMin(value = "0.01", message = "Quantity must be greater than 0")
    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal quantity;

    @NotNull(message = "Purchase price cannot be null")
    @DecimalMin(value = "0.01", message = "Purchase price must be greater than 0")
    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal purchasePrice;

    @NotNull(message = "Current price cannot be null")
    @DecimalMin(value = "0.01", message = "Current price must be greater than 0")
    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal currentPrice;

    @Column(columnDefinition = "TEXT")
    private String notes;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owned_by", nullable = false)
    private User ownedBy;

    @Column(nullable = false)
    @Builder.Default
    private Boolean deleted = false;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    /**
     * Calculates the total cost of all shares
     */
    public BigDecimal getTotalCost() {
        return quantity.multiply(purchasePrice);
    }

    /**
     * Calculates the current market value
     */
    public BigDecimal getCurrentValue() {
        return quantity.multiply(currentPrice);
    }

    /**
     * Calculates the profit/loss
     */
    public BigDecimal getProfitLoss() {
        return getCurrentValue().subtract(getTotalCost());
    }

    /**
     * Calculates the gain/loss percentage
     */
    public BigDecimal getGainLossPercentage() {
        if (getTotalCost().compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }
        return getProfitLoss().divide(getTotalCost(), 4, java.math.RoundingMode.HALF_UP)
                .multiply(new BigDecimal("100"));
    }
}
