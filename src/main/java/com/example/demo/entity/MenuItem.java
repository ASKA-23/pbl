package com.example.demo.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("menuitem") // 对应数据库表名
public class MenuItem {

    @Id
    private Long id;
    private String name;
    private String description;
    private Double price;

    // --- 新增字段 ---
    // value = "image_url" 对应数据库里的列名 image_url
    // 如果数据库列名也是 imageUrl (驼峰)，则不需要 @Column
    @Column("image_url")
    private String imageUrl;

    // --- Getters and Setters (必须补全，否则Service无法存取) ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}