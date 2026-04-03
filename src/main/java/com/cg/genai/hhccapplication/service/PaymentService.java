package com.cg.genai.hhccapplication.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.genai.hhccapplication.dto.PaymentDto;
import com.cg.genai.hhccapplication.entity.Payment;
import com.cg.genai.hhccapplication.entity.User;
import com.cg.genai.hhccapplication.repository.PaymentRepository;
import com.stripe.model.PaymentIntent;

import jakarta.transaction.Transactional;

@Service
public class PaymentService {
    @Autowired
    private PaymentRepository paymentRepository;
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private StripeService stripeService;;

    @Transactional
    public PaymentDto makePayment(PaymentDto paymentDto, String userName) throws Exception {
    	 Payment payment=convertToEntity(paymentDto,userName);
    	try {
    	 
    	PaymentIntent paymentIntent=stripeService.createPaymentIntent(paymentDto.getAmount().longValue(), "USD", paymentDto.getPaymentMethod());
    	System.out.println("paymentIntent>>>>"+paymentIntent);
    	payment.setStatus(paymentIntent.getStatus());
		/*if (paymentIntent == null || !"succeeded".equals(paymentIntent.getStatus())) {
			throw new RuntimeException("Payment failed or was not successful");
		}*/
      } catch (Exception e) {
    	  payment.setStatus("Failure");
	  }
		
    	
        
        payment.setPaymentDate(LocalDateTime.now());
        payment= paymentRepository.save(payment);
        paymentDto.setId(payment.getId());
        return paymentDto;
    }

    public PaymentDto updatePaymentStatus(UUID paymentId, String status) {
        Payment payment = paymentRepository.findById(paymentId).orElse(null);
        if (payment != null) {
            payment.setStatus(status);
            return convertToDto(paymentRepository.save(payment));
        }
        return null;
    }

    public List<PaymentDto> getPaymentsByUserName( String userName) {
        return paymentRepository.findByUserName(userName).stream()
				.map(this::convertToDto)
				.toList();
    }
    public List<PaymentDto> getAllPayments() {
        return paymentRepository.findAll().stream()
				.map(this::convertToDto)
				.toList();
    }

    public PaymentDto getPaymentByScheduleId(UUID scheduleId) {
         Payment pay=paymentRepository.findByScheduleId(scheduleId).orElseThrow(() -> new RuntimeException("Payment not found for schedule ID: " + scheduleId));
         return convertToDto(pay);
    }
    private Payment convertToEntity(PaymentDto paymentDto,String userName) {
    	User user = userService.findByUsername(userName);
		Payment payment = new Payment();
		if (paymentDto.getId() != null) {
			payment.setId(paymentDto.getId());
		}
		payment.setAmount(paymentDto.getAmount());
		payment.setPaymentMethod(paymentDto.getPaymentMethod());
		payment.setUser(user);
		payment.setStatus(paymentDto.getStatus());
		payment.setScheduleId(paymentDto.getScheduleId());
		return payment;
	}
	private PaymentDto convertToDto(Payment payment) {
		PaymentDto dto = new PaymentDto();
		dto.setId(payment.getId());
		dto.setAmount(payment.getAmount());
		dto.setPaymentMethod(payment.getPaymentMethod());
		dto.setScheduleId(payment.getScheduleId());
		dto.setPaymentDate(payment.getPaymentDate());
		dto.setStatus(payment.getStatus());
		return dto;
	}
}
