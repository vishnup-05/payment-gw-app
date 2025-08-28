package com.payment.gateway.payment;

import com.payment.gateway.PaymentGatewayApplication;
import com.stripe.model.PaymentIntent;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = PaymentGatewayApplication.class)
@AutoConfigureMockMvc
public class PaymentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void createPaymentIntent() throws Exception {
        PaymentIntent paymentIntent = new PaymentIntent();
        paymentIntent.setClientSecret("test_secret");

        try (MockedStatic<PaymentIntent> mockedStatic = Mockito.mockStatic(PaymentIntent.class)) {
            mockedStatic.when(() -> PaymentIntent.create(any(com.stripe.param.PaymentIntentCreateParams.class))).thenReturn(paymentIntent);

            mockMvc.perform(post("/payment")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content("{\"amount\":1000,\"currency\":\"usd\"}"))
                    .andExpect(status().isOk())
                    .andExpect(content().string("test_secret"));
        }
    }
}