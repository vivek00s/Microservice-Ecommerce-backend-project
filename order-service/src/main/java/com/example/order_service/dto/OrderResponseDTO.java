package com.example.order_service.dto;



public class OrderResponseDTO {

    private Long id;
    private Integer quantity;
    private Double totalPrice;
    private UserDTO user;
    private ProductDTO product;

    public OrderResponseDTO() {
    }

    public OrderResponseDTO(Long id, Integer quantity, Double totalPrice, UserDTO user, ProductDTO product) {
        this.id = id;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
        this.user = user;
        this.product = product;
    }

    public Long getId() {
        return id;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public Double getTotalPrice() {
        return totalPrice;
    }

    public UserDTO getUser() {
        return user;
    }

    public ProductDTO getProduct() {
        return product;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public void setTotalPrice(Double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public void setUser(UserDTO user) {
        this.user = user;
    }

    public void setProduct(ProductDTO product) {
        this.product = product;
    }
}
