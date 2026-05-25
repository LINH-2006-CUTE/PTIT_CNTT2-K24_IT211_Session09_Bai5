package com.example.session09_it211_bai5.service;

import org.springframework.stereotype.Service;

@Service
public class OrderService {
    public void createOrder() {
        throw new RuntimeException("Đứt kết nối DB!");
    }
}