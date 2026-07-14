package com.example.ticketing.config;

import com.twilio.Twilio;
import jakarta.annotation.PostConstruct;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.slf4j.Logger;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "twilio")
@Data
@NoArgsConstructor
public class TwilioConfig {
    private String accountSid;
    private String authToken;
    private String phoneNumber;


    @PostConstruct
    public void initTwilio() {
        Twilio.init(accountSid, authToken);
    }
}
