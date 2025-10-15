package org.acme.hibernate.orm.entity;

import java.util.ArrayList;

import jakarta.json.Json;
import jakarta.json.JsonArrayBuilder;
import jakarta.json.JsonObjectBuilder;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

// @Entity
// @Table(indexes = {
//         @Index(columnList = "name")
// })
public class DatasetType {
    public static final String DATASET_TYPE_DATASET = "dataset";
    public static final String DATASET_TYPE_SOFTWARE = "software";
    public static final String DATASET_TYPE_WORKFLOW = "workflow";
    public static final String DEFAULT_DATASET_TYPE = DATASET_TYPE_DATASET;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Any constraints? @Pattern regexp?
    @Column(nullable = false)
    private String name;

    /**
     * The metadata blocks this dataset type is linked to.
     */
    // @ManyToMany(cascade = {CascadeType.MERGE})
    // private List<MetadataBlock> metadataBlocks = new ArrayList<>();
    
    /**
     * The Licenses this dataset type is linked to.
     */
    // @ManyToMany(cascade = {CascadeType.MERGE})
    // private List<License> licenses = new ArrayList<>();

    public DatasetType() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // public List<MetadataBlock> getMetadataBlocks() {
    //     return metadataBlocks;
    // }

    // public void setMetadataBlocks(List<MetadataBlock> metadataBlocks) {
    //     this.metadataBlocks = metadataBlocks;
    // }
    
    // public List<License> getLicenses() {
    //     return licenses;
    // }

    // public void setLicenses(List<License> licenses) {
    //     this.licenses = licenses;
    // }

    public JsonObjectBuilder toJson() {
        JsonArrayBuilder linkedMetadataBlocks = Json.createArrayBuilder();
        // for (MetadataBlock metadataBlock : this.getMetadataBlocks()) {
        //     linkedMetadataBlocks.add(metadataBlock.getName());
        // }
        JsonArrayBuilder availableLicenses = Json.createArrayBuilder();
        // for (License license : this.getLicenses()) {
        //     availableLicenses.add(license.getName());
        // }
        return Json.createObjectBuilder()
                .add("id", getId())
                .add("name", getName())
                .add("linkedMetadataBlocks", linkedMetadataBlocks)
                .add("availableLicenses", availableLicenses);
    }

}
