package com.example.btvn.models.services.impl;

import com.example.btvn.models.entities.Product;
import com.example.btvn.models.repositories.ProductRepository;
import com.example.btvn.models.services.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }
}
