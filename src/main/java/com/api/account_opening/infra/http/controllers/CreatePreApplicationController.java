package com.api.account_opening.infra.http.controllers;

import com.api.account_opening.AccountOpeningApplication;
import com.api.account_opening.infra.http.model.AccountOpeningApplicationRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class CreatePreApplicationController {
    private static final Logger logger = LoggerFactory.getLogger(CreatePreApplicationController.class);

    @PostMapping("/applications/prospect")
    public void createPreApplication(@RequestBody AccountOpeningApplicationRequest request) {
        logger.info(request.toString());
    }
}
