package com.smsservice.service;

import com.smsservice.config.TwilioConfig;
import com.smsservice.dto.SmsRequest;
import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SmsService {

    @Autowired
    private TwilioConfig config;

    public String sendSms(SmsRequest request) {
        Twilio.init(config.accountSid, config.authToken);

        Message.creator(
                new com.twilio.type.PhoneNumber(request.getTo()),
                new com.twilio.type.PhoneNumber(config.fromNumber),
                request.getMessage()
        ).create();

        return "✅ SMS sent successfully to " + request.getTo();
    }
}
