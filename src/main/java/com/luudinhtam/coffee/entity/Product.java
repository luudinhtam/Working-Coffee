package com.luudinhtam.coffee.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "Product")
public class Product {

    @Id
    @Column(name = "Id", columnDefinition = "CHAR(4)")
    @NotBlank(message = "Id is required - Please enter Id")
    @Size(min = 4, max = 4, message = "Id length must be 4 characters")
    private String id;

    @Column(name = "Name", columnDefinition = "NVARCHAR(50)", nullable = false) // For Database generate table/column
    @NotBlank(message = "Name is required - Please enter name")
    @Size(min = 5, max = 50, message = "Name length must be between 5 and 50 characters")
    @Pattern(
            regexp = "^(\\p{Lu}\\p{Ll}+)(\\s\\p{Lu}\\p{Ll}+)*$",
            message = "Invalid name"
    )
    private String name;

    @Column(name = "Quantity", nullable = false)
    @NotNull(message = "Quantity is required")
    @Min(value = 5, message = "Quantity must be between 5 and 100")
    @Max(value = 100, message = "Quantity must be between 5 and 100")
    private int quantity;

    @Column(name = "Price", nullable = false)
    @NotNull(message = "Price is required")
    @Min(value = 10_000, message = "Price must be between 10K and 100K")
    @Max(value = 100_000, message = "Price must be between 10K and 100K")
    private double price;

    // Mapping relationship between Category -< Product

    @ManyToOne
    @JoinColumn(name = "CategoryId") // Column FK connect to table Category
    private Category category;

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Product() {
    }

    public Product(String id, String name, int quantity, double price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", quantity=" + quantity +
                ", price=" + price +
                '}';
    }
}
