package athlium.enrollment.model;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;
@Getter
@Entity
@Table(name = "enrollment")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Enrollment {

    @Id
    private UUID id;

    @Column(name = "coach_id", nullable = false)
    private UUID coachId;

    @Column(name = "client_id", nullable = false)
    private UUID clientId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EnrollmentStatus status;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    public Enrollment(UUID coachId, UUID clientId) {
        this.id = UUID.randomUUID();
        this.coachId = coachId;
        this.clientId = clientId;
        this.status = EnrollmentStatus.INVITED;
        this.createdAt = Instant.now();
        this.updatedAt = this.createdAt;
    }

    public void accept() {
        if (status != EnrollmentStatus.INVITED) {
            throw new IllegalStateException("Only INVITED can be accepted");
        }
        status = EnrollmentStatus.ACTIVE;
        updatedAt = Instant.now();
    }

    public void pause() {
        if (status != EnrollmentStatus.ACTIVE) {
            throw new IllegalStateException("Only ACTIVE can be paused");
        }
        status = EnrollmentStatus.PAUSED;
        updatedAt = Instant.now();
    }

    public void cancel() {
        if (status == EnrollmentStatus.CANCELED) return;
        status = EnrollmentStatus.CANCELED;
        updatedAt = Instant.now();
    }
}