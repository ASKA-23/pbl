package com.example.demo.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.MappedCollection;
import org.springframework.data.relational.core.mapping.Table;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Table("orders")
public class Order {
    @Id
    private Long id;

    @Column("total_amount")
    private Double totalAmount;

    private String status;

    @Column("create_time")
    private LocalDateTime createTime;

    // 【新增】客户信息
    @Column("customer_name")
    private String customerName;
    private String address;

    @MappedCollection(idColumn = "order_id", keyColumn = "id")
    private Set<OrderItem> items = new HashSet<>();

    public void addItem(OrderItem item) { this.items.add(item); }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }
    public Set<OrderItem> getItems() { return items; }

    // 新增字段的 Getter/Setter
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}