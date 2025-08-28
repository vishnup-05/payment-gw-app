package com.payment.gateway.payment;

import com.payment.gateway.payment.dto.PaymentRequest;
import com.payment.gateway.payment.service.PaymentService;
import com.stripe.exception.StripeException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/payment")
    public String createPaymentIntent(@RequestBody PaymentRequest paymentRequest) throws StripeException {
        return paymentService.createPaymentIntent(paymentRequest);
    }
}