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
@EntityListeners(BaseAuditListener.class)
@Table(name = "approvals")
public class Approval {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "document_type", length = 50)
    private String documentType;

    @Column(name = "document_id")
    private Long documentId;

    @Column(name = "approved_by")
    private Long approvedBy;

    @ColumnDefault("current_timestamp()")
    @Column(name = "approved_at")
    private Instant approvedAt;

}