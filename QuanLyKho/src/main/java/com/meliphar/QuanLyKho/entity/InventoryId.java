package com.meliphar.QuanLyKho.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.Hibernate;

import java.io.Serializable;
import java.util.Objects;

@Getter
@Setter
@Embeddable
public class InventoryId implements Serializable {
    private static final long serialVersionUID = 4279810862908967188L;
    @Column(name = "batch_id", nullable = false)
    private Long batchId;

    @Column(name = "location", nullable = false, length = 100)
    private String location;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        InventoryId entity = (InventoryId) o;
        return Objects.equals(this.location, entity.location) &&
                Objects.equals(this.batchId, entity.batchId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(location, batchId);
    }

}