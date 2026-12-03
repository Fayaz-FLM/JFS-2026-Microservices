package com.flm.service;

import java.util.List;

import com.flm.dto.PaymentDetailsDTO;
import com.flm.dto.PaymentRequestDTO;

public interface PaymentService {

	public PaymentDetailsDTO makePayment(PaymentRequestDTO paymentRequestDTO);

	public PaymentDetailsDTO getPaymentById(Long id);

	public List<PaymentDetailsDTO> getAllPayments(Long enrollmentId);

}
