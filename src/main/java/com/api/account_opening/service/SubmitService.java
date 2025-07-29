package com.api.account_opening.service;

import com.api.account_opening.infra.http.model.ProspectApplication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

import static com.api.account_opening.util.ApplicationUtil.APPLICATION_COLLECTION;
import static com.api.account_opening.util.ApplicationUtil.PROSPECT_COLLECTION;

@Service
public class SubmitService {

    @Autowired
    MongoTemplate mongoTemplate;

    @Async
    public CompletableFuture<Void> submitApplication(String applicationId) {
        Query query = new Query();
        query.addCriteria(Criteria.where("applicationId").is(applicationId));
        return CompletableFuture.supplyAsync(()->{
            ProspectApplication prospectApplication = mongoTemplate.findOne(query, ProspectApplication.class, PROSPECT_COLLECTION);
            if(prospectApplication==null) {
                throw new IllegalArgumentException("\n\n\nProspect application is not present for applicationId: " + applicationId + "\n\n\n");
            }
            return prospectApplication;
        }).thenApply(prospectApplication -> {
            prospectApplication.setStatus("SUBMITTED");
            if(!mongoTemplate.collectionExists(APPLICATION_COLLECTION)) {
                mongoTemplate.createCollection(APPLICATION_COLLECTION);
            }
            mongoTemplate.save(prospectApplication,APPLICATION_COLLECTION);
            return prospectApplication.getApplicationId();
        }).thenAccept(prospectApplicationId -> {
            mongoTemplate.remove(query,PROSPECT_COLLECTION);
        });
    }
}
