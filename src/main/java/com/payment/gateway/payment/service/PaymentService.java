package com.payment.gateway.payment.service;

import com.payment.gateway.payment.dto.PaymentRequest;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import com.stripe.param.PaymentIntentCreateParams;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;

@Service
public class PaymentService {

    @Value("${stripe.api.key}")
    private String stripeApiKey;

    @PostConstruct
    public void init() {
        Stripe.apiKey = stripeApiKey;
    }

    public String createPaymentIntent(PaymentRequest paymentRequest) throws StripeException {
        PaymentIntentCreateParams.Builder paramsBuilder = 
                PaymentIntentCreateParams.builder()
                        .setAmount(paymentRequest.getAmount())
                        .setCurrency(paymentRequest.getCurrency());

        if (paymentRequest.getCustomerId() != null) {
            paramsBuilder.setCustomer(paymentRequest.getCustomerId());
        }

        if (paymentRequest.getPaymentMethodId() != null) {
            paramsBuilder.setPaymentMethod(paymentRequest.getPaymentMethodId());
        }

        PaymentIntentCreateParams params = paramsBuilder.build();

        PaymentIntent paymentIntent = PaymentIntent.create(params);

        return paymentIntent.getClientSecret();
    }
}
