package athlium.enrollment.dto;

import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record InviteEnrollmentRequest(
        @NotNull UUID coachId,
        @NotNull UUID clientId
) {}