package com.api.account_opening.infra.http.controllers;

import com.api.account_opening.infra.http.mappers.AccountOpeningApplicationMapper;
import com.api.account_opening.infra.http.model.AccountOpeningApplicationRequest;
import com.api.account_opening.infra.http.model.ProspectApplication;
import com.api.account_opening.service.ProspectService;
import com.api.account_opening.service.SubmitService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/v1")
public class SubmitApplicationController {
    private static final Logger logger = LoggerFactory.getLogger(SubmitApplicationController.class);



    @Autowired
    SubmitService submitService;

    @PostMapping("/applications/{applicationId}")
    public CompletableFuture<ResponseEntity<String>> submitApplication(@PathVariable String applicationId) {

        return submitService.submitApplication(applicationId)
                .thenApply(voidResult->ResponseEntity.status(HttpStatus.ACCEPTED)
                        .body("Submit Request Accepted for ApplicationID: "+applicationId))
                .exceptionally(ex -> {
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
                });
    }
}
