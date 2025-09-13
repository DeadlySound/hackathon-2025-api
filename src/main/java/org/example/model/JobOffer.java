package org.example.model;

import org.example.dto.JobOfferFront;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "job_offer")
public class JobOffer implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public int id;

    public String requirements;

    public JobOffer(JobOfferFront jobOfferFront) {
        this.id = jobOfferFront.getId();
        this.requirements = jobOfferFront.getRequirements();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRequirements() {
        return requirements;
    }

    public void setRequirements(String requirements) {
        this.requirements = requirements;
    }
}
