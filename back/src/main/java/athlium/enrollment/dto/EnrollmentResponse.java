package athlium.enrollment.dto;

import athlium.enrollment.model.EnrollmentStatus;
import java.time.Instant;
import java.util.UUID;

public record EnrollmentResponse(
        UUID id,
        UUID coachId,
        UUID clientId,
        EnrollmentStatus status,
        Instant createdAt,
        Instant updatedAt
) {}