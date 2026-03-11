package com.baozistore.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.baozistore.exception.ResourceNotFoundException;
import com.baozistore.model.Customer;
import com.baozistore.repository.CustomerRepository;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> findAll() {
        return customerRepository.findAll();
    }

    public Customer findById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found: " + id));
    }

    public Customer create(Customer customer) {
        customer.setId(null);
        if (customer.getClienteDesde() == null) {
            customer.setClienteDesde(LocalDate.now());
        }
        return customerRepository.save(customer);
    }

    public Customer update(Long id, Customer customer) {
        Customer existing = findById(id);
        existing.setNome(customer.getNome());
        existing.setEmail(customer.getEmail());
        existing.setTelefone(customer.getTelefone());
        if (customer.getClienteDesde() != null) {
            existing.setClienteDesde(customer.getClienteDesde());
        }
        return customerRepository.save(existing);
    }

    public void delete(Long id) {
        Customer existing = findById(id);
        customerRepository.delete(existing);
    }
}
