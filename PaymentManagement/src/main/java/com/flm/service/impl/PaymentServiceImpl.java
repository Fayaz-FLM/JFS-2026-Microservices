package com.flm.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.flm.builder.PaymentBuilder;
import com.flm.dao.EnrollmentRepository;
import com.flm.dao.PaymentRepository;
import com.flm.dto.PaymentDetailsDTO;
import com.flm.dto.PaymentRequestDTO;
import com.flm.entity.Enrollment;
import com.flm.entity.Payment;
import com.flm.enums.EnrollmentStatus;
import com.flm.enums.PaymentStatus;
import com.flm.exception.EnrollmentNotFoundException;
import com.flm.exception.InvalidEnrollmentStateException;
import com.flm.exception.PaymentNotFoundException;
import com.flm.service.PaymentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

	private final PaymentRepository paymentRepository;

	private final EnrollmentRepository enrollmentRepository;

	@Override
	@Transactional
	public PaymentDetailsDTO makePayment(PaymentRequestDTO paymentRequestDTO) {

		Enrollment enrollment = enrollmentRepository
				.findByIdAndStatusNot(paymentRequestDTO.enrollmentId(), EnrollmentStatus.CANCELLED)
				.orElseThrow(() -> new EnrollmentNotFoundException(paymentRequestDTO.enrollmentId()));

		if (enrollment.getStatus() == EnrollmentStatus.ACTIVE) {
			throw new InvalidEnrollmentStateException("Enrollment is already paid");
		}

		PaymentStatus status = paymentRequestDTO.success() ? PaymentStatus.SUCCESS : PaymentStatus.FAILED;

		Payment payment = PaymentBuilder.buildPayment(enrollment, status, generateTransactionId());

		Payment savedPayment = paymentRepository.save(payment);

		if (status == PaymentStatus.SUCCESS) {
			enrollment.setStatus(EnrollmentStatus.ACTIVE);
			enrollmentRepository.save(enrollment);
		}

		return PaymentBuilder.buildPaymentDetailsDTOFromPayment(savedPayment);

	}

	@Override
	@Transactional(readOnly = true)
	public PaymentDetailsDTO getPaymentById(Long id) {

		Payment payment = paymentRepository.findById(id)
				.orElseThrow(() -> new PaymentNotFoundException(id));

		return PaymentBuilder.buildPaymentDetailsDTOFromPayment(payment);

	}

	@Override
	@Transactional(readOnly = true)
	public List<PaymentDetailsDTO> getAllPayments(Long enrollmentId) {

		List<Payment> payments = (enrollmentId == null)
				? paymentRepository.findAll()
				: paymentRepository.findByEnrollmentId(enrollmentId);

		return payments.stream()
				.map(PaymentBuilder::buildPaymentDetailsDTOFromPayment)
				.toList();

	}

	private String generateTransactionId() {

		return "TXN" + UUID.randomUUID().toString().replace("-", "").substring(0, 12).toUpperCase();

	}

}
