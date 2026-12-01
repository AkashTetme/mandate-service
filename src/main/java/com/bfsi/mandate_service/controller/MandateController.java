package com.bfsi.mandate_service.controller;

import com.bfsi.mandate_service.dto.MandateRequest;
import com.bfsi.mandate_service.dto.MandateResponse;
import com.bfsi.mandate_service.repository.DatabaseRepository;
import com.bfsi.mandate_service.service.MandateService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/mandates")
public class MandateController {

    @Autowired
    MandateService mandateService;

    private final DatabaseRepository databaseRepository;

    public MandateController(DatabaseRepository databaseRepository) {
        this.databaseRepository = databaseRepository;
    }

    /* Health and DB related API's */

    @GetMapping("/health")
    public Map<String,Object> health(){
        return Map.of("service","mandate-service",
                "status","UP",
                "timestamp",Instant.now());
    }

    @GetMapping("/db-check")
    public Map<String,String> checkDatabaseConnection(){
        return Map.of("database",databaseRepository.checkConnection());
    }

    /* Mandate related API's */

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MandateResponse createMandate(@Valid @RequestBody MandateRequest request){
        return databaseRepository.save(request);
    }

    @GetMapping("/{mandateId}")
    public MandateResponse getMandateById(@PathVariable String mandateId){

        MandateResponse response = databaseRepository.findById(mandateId);

        if (response == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Mandate not found: " + mandateId);
        }

        return response;
    }
}
