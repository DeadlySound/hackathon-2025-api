package org.example.dao;

import org.example.model.JobOffer;
import org.springframework.stereotype.Repository;

@Repository
public class JobOfferHibernateDao extends HibernateDAO<JobOffer> implements JobOfferDao {

    @Override
    protected Class<JobOffer> getEntityClass() {
        return JobOffer.class;
    }


}
