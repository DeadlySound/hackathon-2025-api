package org.example.dto;

import lombok.Data;

@Data
public class JobOfferFront {

    public int id;

    public String requirements;

    public JobOfferFront() {
    }

    public JobOfferFront(org.example.model.JobOffer jobOffer) {
        this.id = jobOffer.getId();
        this.requirements = jobOffer.getRequirements();
    }
}
