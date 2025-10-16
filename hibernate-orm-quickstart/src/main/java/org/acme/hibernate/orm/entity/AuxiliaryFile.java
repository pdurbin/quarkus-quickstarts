package org.acme.hibernate.orm.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

// @Entity
public class AuxiliaryFile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The data file that this AuxiliaryFile belongs to
     * a data file may have many auxiliaryFiles
     */
    @ManyToOne
    @JoinColumn(nullable = false)
    private DataFile dataFile;
}