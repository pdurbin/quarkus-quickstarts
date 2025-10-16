package org.acme.hibernate.orm.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

// @Entity
// @Table(indexes = {
//         @Index(columnList = "name")
// })
public class Dataverse extends DvObjectContainer {

    @NotBlank(message = "Name cannot be blank")
    @Column(nullable = false)
    private String name;

}
