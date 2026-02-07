package com.meliphar.QuanLyKho.entity;

import com.meliphar.QuanLyKho.audit.BaseAuditListener;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@EntityListeners(BaseAuditListener.class)
@Table(name = "batches")
public class Batch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "material_id", nullable = false)
    private Material material;

    @Column(name = "batch_no", length = 100)
    private String batchNo;

    @ColumnDefault("'QUARANTINE'")
    @Lob
    @Column(name = "status")
    private String status;

    @Column(name = "expiry_date")
    private LocalDate expiryDate;

    @ColumnDefault("current_timestamp()")
    @Column(name = "created_at")
    private Instant createdAt;

}