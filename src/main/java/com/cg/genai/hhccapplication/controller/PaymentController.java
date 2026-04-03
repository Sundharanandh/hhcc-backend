package com.cg.genai.hhccapplication.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cg.genai.hhccapplication.dto.PaymentDto;
import com.cg.genai.hhccapplication.entity.Payment;
import com.cg.genai.hhccapplication.service.PaymentService;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "*")
public class PaymentController {
    @Autowired
    private PaymentService paymentService;

    @PreAuthorize("hasRole('USER')")
    @PostMapping
    public ResponseEntity<PaymentDto> makePayment(@RequestBody PaymentDto paymentDto,Authentication authentication) throws Exception {
    	User userDetails = (User) authentication.getPrincipal();
        String userName = userDetails.getUsername();
        System.out.println("DTO>>>>"+paymentDto);
        return ResponseEntity.ok(paymentService.makePayment(paymentDto,userName));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{paymentId}")
    public ResponseEntity<PaymentDto> updatePaymentStatus(@PathVariable UUID paymentId, @RequestBody PaymentDto paymentDto) {
        return ResponseEntity.ok(paymentService.updatePaymentStatus(paymentId, paymentDto.getStatus()));
    }

    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<List<PaymentDto>> getPaymentsByUserId(Authentication authentication) {
    	User userDetails = (User) authentication.getPrincipal();
        String userName = userDetails.getUsername();
        return ResponseEntity.ok(paymentService.getPaymentsByUserName(userName));
    }

    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    @GetMapping("/schedule/{scheduleId}")
    public ResponseEntity<PaymentDto> getPaymentByScheduleId(@PathVariable UUID scheduleId) {
        return ResponseEntity.ok(paymentService.getPaymentByScheduleId(scheduleId));
    }
}
