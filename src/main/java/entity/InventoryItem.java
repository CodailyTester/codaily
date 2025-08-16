// Entity
package com.glucohealth.inventory.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class InventoryItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;      // 품목명
    private int quantity;     // 수량
    private String unit;      // 단위 (ex: 개, 박스)

    public void addStock(int count) {
        this.quantity += count;
    }

    public void removeStock(int count) {
        if (this.quantity < count) {
            throw new IllegalArgumentException("재고 부족");
        }
        this.quantity -= count;
    }
}
