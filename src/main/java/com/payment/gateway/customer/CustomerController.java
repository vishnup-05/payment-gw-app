package com.payment.gateway.customer;

import com.payment.gateway.customer.Customer;
import com.payment.gateway.customer.service.CustomerService;
import com.payment.gateway.customer.dto.AddPaymentMethodRequest;
import com.payment.gateway.customer.dto.CreateCustomerRequest;
import com.stripe.model.PaymentMethod;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentMethodCollection;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping
    public Customer createCustomer(@RequestBody CreateCustomerRequest createCustomerRequest) throws StripeException {
        return customerService.createCustomer(createCustomerRequest.getEmail(), createCustomerRequest.getName());
    }

    @PostMapping("/{customerId}/payment-methods")
    public PaymentMethod addPaymentMethod(@PathVariable String customerId, @RequestBody AddPaymentMethodRequest addPaymentMethodRequest) throws StripeException {
        return customerService.addPaymentMethod(customerId, addPaymentMethodRequest.getPaymentMethodId());
    }

    @GetMapping("/{customerId}/payment-methods")
    public PaymentMethodCollection getPaymentMethods(@PathVariable String customerId) throws StripeException {
        return customerService.getPaymentMethods(customerId);
    }
}
