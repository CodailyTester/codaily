// Entity
package com.glucohealth.inventory.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "inventory_items")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class InventoryItem {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false) private String name;

    @Column(nullable = false)
    private int quantity;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProductStatus status; // ON_SALE / OUT_OF_STOCK

    // 비즈니스 로직: 수량을 지정(set)하고 상태 자동 갱신
    public void setQuantityAndSyncStatus(int newQty) {
        this.quantity = Math.max(0, newQty);
        // ✅ 체크리스트: "재고 수량이 0이 되면 상품 상태를 '품절'로 변경"
        this.status = (this.quantity == 0) ? ProductStatus.OUT_OF_STOCK : ProductStatus.ON_SALE;
    }

    // 편의 메서드: 증감
    public void addStock(int delta) {
        setQuantityAndSyncStatus(this.quantity + delta);
    }

    public void removeStock(int delta) {
        setQuantityAndSyncStatus(this.quantity - delta);
    }
}