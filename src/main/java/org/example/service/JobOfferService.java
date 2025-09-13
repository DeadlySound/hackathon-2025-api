package org.example.service;

import org.example.dao.JobOfferDao;
import org.example.dto.JobOfferFront;
import org.example.model.JobOffer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class JobOfferService {

    @Autowired
    private JobOfferDao jobOfferDao;

    public JobOfferFront addJobOffer(JobOfferFront jobOfferFront) {
        JobOffer jo= new JobOffer(jobOfferFront);
        jobOfferDao.save(jo);
        return new JobOfferFront(jo);
    }
}
