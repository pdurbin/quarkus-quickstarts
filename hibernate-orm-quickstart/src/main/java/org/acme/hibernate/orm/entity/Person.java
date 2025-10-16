package org.acme.hibernate.orm.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = true)
    private String githubUsername;

    @Column(nullable = true)
    private long zulipId;

    @Column(nullable = true)
    private String orcid;

    // private Installation primaryInstallation;
    // https://docs.hibernate.org/orm/6.1/userguide/html_single/#associations-many-to-many
    @ManyToMany(cascade = { CascadeType.PERSIST, CascadeType.MERGE })
    private List<Installation> installations = new ArrayList<>();


/*
ALTER TABLE person
ADD COLUMN primary_installation_id bigint,
ADD CONSTRAINT fk_person_primary_installation
  FOREIGN KEY (primary_installation_id)
  REFERENCES installation(id);
*/

}
