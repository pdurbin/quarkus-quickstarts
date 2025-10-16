package org.acme.hibernate.orm.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

// @Entity
public class Address {

    @Id
    @GeneratedValue
    private Long id;

}
