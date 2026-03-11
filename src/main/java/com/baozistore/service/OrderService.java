package com.baozistore.service;

import com.baozistore.exception.ResourceNotFoundException;
import com.baozistore.model.Customer;
import com.baozistore.model.Order;
import com.baozistore.model.Product;
import com.baozistore.repository.CustomerRepository;
import com.baozistore.repository.OrderRepository;
import com.baozistore.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository,
                        CustomerRepository customerRepository,
                        ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
    }

    public List<Order> findAll() {
        return orderRepository.findAll();
    }

    public Order findById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found: " + id));
    }

    public Order create(Long customerId, Long productId, int quantidade) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found: " + customerId));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + productId));

        Order order = new Order();
        order.setCustomer(customer);
        order.setProduct(product);
        order.setQuantidade(quantidade);

        return orderRepository.save(order);
    }

    public Order update(Long id, Long customerId, Long productId, int quantidade) {
        Order existing = findById(id);

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found: " + customerId));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + productId));

        existing.setCustomer(customer);
        existing.setProduct(product);
        existing.setQuantidade(quantidade);

        return orderRepository.save(existing);
    }

    public void delete(Long id) {
        Order existing = findById(id);
        orderRepository.delete(existing);
    }
}
