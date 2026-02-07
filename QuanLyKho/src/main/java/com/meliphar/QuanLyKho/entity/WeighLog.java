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
@Table(name = "weigh_logs")
public class WeighLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "scale_id", nullable = false)
    private Scale scale;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "batch_id", nullable = false)
    private Batch batch;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "gross_weight", precision = 15, scale = 4)
    private BigDecimal grossWeight;

    @Column(name = "tare_weight", precision = 15, scale = 4)
    private BigDecimal tareWeight;

    @Column(name = "net_weight", precision = 15, scale = 4)
    private BigDecimal netWeight;

    @ColumnDefault("current_timestamp()")
    @Column(name = "created_at")
    private Instant createdAt;

}