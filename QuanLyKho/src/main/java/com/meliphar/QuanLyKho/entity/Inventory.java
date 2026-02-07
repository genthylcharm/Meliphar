package com.meliphar.QuanLyKho.entity;

import com.meliphar.QuanLyKho.audit.BaseAuditListener;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
@Entity
@EntityListeners(BaseAuditListener.class)
@Table(name = "inventory")
public class Inventory {
    @EmbeddedId
    private InventoryId id;

    @MapsId("batchId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "batch_id", nullable = false)
    private Batch batch;

    @Column(name = "quantity", precision = 15, scale = 4)
    private BigDecimal quantity;

    @ColumnDefault("current_timestamp()")
    @Column(name = "last_updated")
    private Instant lastUpdated;

}