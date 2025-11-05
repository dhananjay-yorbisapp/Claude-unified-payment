package com.yorbisapp.entity.OnboardingWorkflow;

import java.io.Serializable;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import com.yorbisapp.entity.CoreEntities.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_onboarding_documents")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OnboardingDocument implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long documentId;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "parking_id")
    private ParkingStation parkingStation;
    @Column(unique = true, length = 36)
    private String documentGuid;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DocumentType documentType;
    @Column(nullable = false)
    private String documentName;
    @Column(nullable = false)
    private String documentFilePath;
    private Long documentSize;
    private String documentMimeType;
    @Builder.Default
    private Boolean isVerified = false;
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private VerificationStatus verificationStatus = VerificationStatus.PENDING;
    private String verificationNotes;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "verified_by")
    private User verifiedBy;
    @CreationTimestamp
    private LocalDateTime uploadedAt;
    private LocalDateTime verifiedAt;

    public enum DocumentType {
        ID_PROOF, TAX_ID, INCORPORATION_CERT, BANK_STATEMENT, UTILITY_BILL, ADDRESS_PROOF, RFI
    }

    public enum VerificationStatus {
        PENDING, APPROVED, REJECTED
    }
}
