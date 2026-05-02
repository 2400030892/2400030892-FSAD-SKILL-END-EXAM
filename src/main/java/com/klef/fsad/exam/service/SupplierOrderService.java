package com.klef.fsad.exam.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.SupplierOrder;
import com.klef.fsad.exam.repository.SupplierOrderRepository;

@Service
public class SupplierOrderService {

    @Autowired
    private SupplierOrderRepository repository;

    public SupplierOrder addOrder(SupplierOrder order) {
        if (order.getId() == null) {
            throw new IllegalArgumentException("SupplierOrder ID must be provided manually.");
        }
        if (repository.existsById(order.getId())) {
             throw new IllegalArgumentException("Order ID already exists.");
        }
        return repository.save(order);
    }

    public List<SupplierOrder> getAllOrders() {
        return repository.findAll();
    }
}