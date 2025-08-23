package com.api.account_opening.infra.http.controllers;

import com.api.account_opening.infra.http.mappers.AccountOpeningApplicationMapper;
import com.api.account_opening.infra.http.model.AccountOpeningApplicationRequest;
import com.api.account_opening.infra.http.model.ProspectApplication;
import com.api.account_opening.service.ProspectService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class CreatePreApplicationController {
    private static final Logger logger = LoggerFactory.getLogger(CreatePreApplicationController.class);

    @Autowired
    AccountOpeningApplicationMapper mapper;

    @Autowired
    ProspectService prospectService;

    ObjectMapper mapping = new ObjectMapper();
    @PostMapping("/applications/prospect")
    public String createPreApplication(@RequestBody AccountOpeningApplicationRequest request) throws JsonProcessingException {


        String requestJson = mapping.writeValueAsString(request);
        logger.info("Request Body {}",requestJson);
        ProspectApplication application = mapper.mapApplicationToProspect(request);
        return prospectService.createProspect(application);
    }
}
