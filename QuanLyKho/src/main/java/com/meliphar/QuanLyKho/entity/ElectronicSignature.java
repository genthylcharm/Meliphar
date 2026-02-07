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
@Table(name = "electronic_signatures")
public class ElectronicSignature {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "document_type", nullable = false, length = 50)
    private String documentType;

    @Column(name = "document_id", nullable = false)
    private Long documentId;

    @Column(name = "action", nullable = false, length = 50)
    private String action;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "signed_by", nullable = false)
    private User signedBy;

    @Column(name = "meaning", nullable = false)
    private String meaning;

    @ColumnDefault("current_timestamp()")
    @Column(name = "signed_at")
    private Instant signedAt;

}