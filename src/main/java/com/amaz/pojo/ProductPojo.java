package com.amaz.pojo;

import jakarta.validation.constraints.NotNull;

import java.util.Date;
import java.util.Objects;

public class ProductPojo {

    private int productId;
    private String name;
    private int quantity;
    private int rating;
    private double price;
    private String manufacturer;
    private Date date;


    public ProductPojo(int productId, String name, int quantity, int rating, double price, String manufacturer, Date date) {
        this.productId = productId;
        this.name = name;
        this.quantity = quantity;
        this.rating = rating;
        this.price = price;
        this.manufacturer = manufacturer;
        this.date = date;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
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

    public @NotNull(message = "rating is required") int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ProductPojo that = (ProductPojo) o;
        return productId == that.productId && quantity == that.quantity && rating == that.rating && Double.compare(price, that.price) == 0 && Objects.equals(name, that.name) && Objects.equals(manufacturer, that.manufacturer) && Objects.equals(date, that.date);
    }

    @Override
    public int hashCode() {
        return Objects.hash(productId, name, quantity, rating, price, manufacturer, date);
    }

    @Override
    public String toString() {
        return "ProductPojo{" +
                "productId=" + productId +
                ", name='" + name + '\'' +
                ", quantity=" + quantity +
                ", rating=" + rating +
                ", price=" + price +
                ", manufacturer='" + manufacturer + '\'' +
                ", date=" + date +
                '}';
    }
}

