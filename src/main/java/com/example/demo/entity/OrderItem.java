package com.example.demo.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.data.relational.core.mapping.Column;

@Table("order_items")
public class OrderItem {

    @Id
    private Long id;

    @Column("menu_item_id")
    private Long menuItemId; // 对应菜品ID

    private Integer quantity; // 数量

    private Double price;    // 单价

    // 无参构造函数（Spring Data 需要）
    public OrderItem() {}

    // 带参构造函数
    public OrderItem(Long menuItemId, Integer quantity, Double price) {
        this.menuItemId = menuItemId;
        this.quantity = quantity;
        this.price = price;
    }

    // ==========================================
    // ★★★ 必须补全以下 Getter 方法，否则前端拿不到数据 ★★★
    // ==========================================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getMenuItemId() {
        return menuItemId;
    }

    public void setMenuItemId(Long menuItemId) {
        this.menuItemId = menuItemId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}