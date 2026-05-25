package com.example.session09_it211_bai5.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Aspect
@Component
@Slf4j
public class SystemFailureMonitorAspect {

    @AfterThrowing(pointcut = "execution(* com.example.session09_it211_bai5.service.OrderService.*(..))", throwing = "ex")
    public void logAfterThrowing(Exception ex) {
        MDC.put("requestId", UUID.randomUUID().toString());
        log.error("Hệ thống phát hiện lỗi: {} - Chi tiết: {}", ex.getMessage(), ex.getClass().getSimpleName());
        MDC.clear();
    }
}