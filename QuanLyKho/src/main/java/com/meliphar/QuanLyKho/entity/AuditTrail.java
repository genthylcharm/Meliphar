package com.meliphar.QuanLyKho.entity;

import com.meliphar.QuanLyKho.audit.BaseAuditListener;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "audit_trail")
@EntityListeners(BaseAuditListener.class)
public class  AuditTrail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "table_name", length = 100)
    private String tableName;

    @Column(name = "record_id")
    private Long recordId;

    @Lob
    @Column(name = "action")
    private String action;

    @Lob
    @Column(name = "old_value")
    private String oldValue;

    @Lob
    @Column(name = "new_value")
    private String newValue;

    @Column(name = "changed_by")
    private Long changedBy;

    @ColumnDefault("current_timestamp()")
    @Column(name = "changed_at")
    private Instant changedAt;

}