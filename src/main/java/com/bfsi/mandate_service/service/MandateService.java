package com.bfsi.mandate_service.service;

import com.bfsi.mandate_service.dto.MandateRequest;
import com.bfsi.mandate_service.dto.MandateResponse;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
public class MandateService {

    public MandateResponse createMandate(MandateRequest request){

        String mandateId = UUID.randomUUID().toString();

        return new MandateResponse(
                mandateId,
                request.customerId(),
                request.amount(),
                request.frequency(),
                "PENDING",
                Instant.now()
        );
    }

}
