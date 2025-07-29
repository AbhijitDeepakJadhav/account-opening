package com.api.account_opening.service;

import com.api.account_opening.infra.http.model.ProspectApplication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static com.api.account_opening.util.ApplicationUtil.PROSPECT_COLLECTION;

@Service
public class ProspectService {


    @Autowired
    MongoTemplate mongoTemplate;

    @Transactional
    public String createProspect(ProspectApplication prospectApplication) {
        if(!mongoTemplate.collectionExists(PROSPECT_COLLECTION)) {
            mongoTemplate.createCollection(PROSPECT_COLLECTION);
        }
        return mongoTemplate.save(prospectApplication,PROSPECT_COLLECTION).getApplicationId();
    }
}
