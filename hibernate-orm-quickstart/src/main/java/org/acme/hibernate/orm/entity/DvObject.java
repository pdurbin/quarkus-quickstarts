package org.acme.hibernate.orm.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

// @Entity
// Inheritance strategy "JOINED" will create 4 db tables -
// the top-level dvobject, with the common columns, and the 3 child classes -
// dataverse, dataset and datafile. The ids from the main table will be reused
// in the child tables. (i.e., the id sequences will be "sparse" in the 3
// child tables). Tested, appears to be working properly. -- L.A. Nov. 4 2014
// @Inheritance(strategy = InheritanceType.JOINED)
// @Table(indexes = {@Index(columnList="dtype")
// , @Index(columnList="owner_id")
// , @Index(columnList="creator_id")
// , @Index(columnList="releaseuser_id")
// , @Index(columnList="authority,protocol, UPPER(identifier)",
// name="INDEX_DVOBJECT_authority_protocol_upper_identifier")},
// uniqueConstraints = {@UniqueConstraint(columnNames =
// {"authority,protocol,identifier"}),@UniqueConstraint(columnNames =
// {"owner_id,storageidentifier"})})
// public abstract class DvObject implements java.io.Serializable {
public abstract class DvObject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(insertable = false, updatable = false)
    private String dtype;

    public enum DType {
        Dataverse("Dataverse"), Dataset("Dataset"), DataFile("DataFile");

        String dtype;

        DType(String dt) {
            dtype = dt;
        }

        public String getDType() {
            return dtype;
        }
    }

    @ManyToOne
    @JoinColumn(name = "resourcetype_id", nullable = false)
    private ResourceType resourceType;

}
