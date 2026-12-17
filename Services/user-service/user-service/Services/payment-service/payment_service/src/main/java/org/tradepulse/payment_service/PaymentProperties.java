package org.tradepulse.payment_service;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "payment")
public class PaymentProperties {

    private Session session = new Session();

    private Mpesa mpesa = new Mpesa();

    private Stripe stripe = new Stripe();

    @Getter
    @Setter
    public static class Session {

        private long expirationMinutes = 30;

    }


    @Getter
    @Setter
    public static class Mpesa {

        private boolean enabled = true;

    }

    @Getter
    @Setter
    public static class Stripe {

        private boolean enabled = true;

    }

    @Configuration
    @EnableConfigurationProperties(PaymentProperties.class)
    public class PaymentConfiguration {
    }

}
