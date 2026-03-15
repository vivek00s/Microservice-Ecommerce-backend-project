package com.example.order_service.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.order_service.dto.OrderResponseDTO;
import com.example.order_service.dto.ProductDTO;
import com.example.order_service.dto.UserDTO;
import com.example.order_service.entity.Order;
import com.example.order_service.repository.OrderRepository;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final RestTemplate restTemplate;

    public OrderService(OrderRepository orderRepository, RestTemplate restTemplate) {
        this.orderRepository = orderRepository;
        this.restTemplate = restTemplate;
    }

    // CREATE ORDER
    public Order createOrder(Order order) {

        if (order.getUserId() == null) {
            throw new RuntimeException("userId is required");
        }

        if (order.getProductId() == null) {
            throw new RuntimeException("productId is required");
        }

        if (order.getQuantity() == null) {
            throw new RuntimeException("quantity is required");
        }

        String userUrl = "http://localhost:8081/users/" + order.getUserId();
        UserDTO user = restTemplate.getForObject(userUrl, UserDTO.class);

        if (user == null) {
            throw new RuntimeException("User not found");
        }

        String productUrl = "http://localhost:8082/products/" + order.getProductId();
        ProductDTO product = restTemplate.getForObject(productUrl, ProductDTO.class);

        if (product == null) {
            throw new RuntimeException("Product not found");
        }

        double totalPrice = product.getPrice() * order.getQuantity();
        order.setTotalPrice(totalPrice);

        return orderRepository.save(order);
    }

    // GET ORDER BY ID
    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    // GET ALL ORDERS
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
    
    public OrderResponseDTO getOrderWithDetails(Long id) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        String userUrl = "http://localhost:8081/users/" + order.getUserId();
        UserDTO user = restTemplate.getForObject(userUrl, UserDTO.class);

        String productUrl = "http://localhost:8082/products/" + order.getProductId();
        ProductDTO product = restTemplate.getForObject(productUrl, ProductDTO.class);

        OrderResponseDTO response = new OrderResponseDTO();

        response.setId(order.getId());
        response.setQuantity(order.getQuantity());
        response.setTotalPrice(order.getTotalPrice());
        response.setUser(user);
        response.setProduct(product);

        return response;
    }
}