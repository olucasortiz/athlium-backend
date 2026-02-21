package athlium.enrollment.controller;

import athlium.enrollment.dto.EnrollmentResponse;
import athlium.enrollment.dto.InviteEnrollmentRequest;
import athlium.enrollment.model.Enrollment;
import athlium.enrollment.service.EnrollmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {

    private final EnrollmentService service;

    public EnrollmentController(EnrollmentService service) {
        this.service = service;
    }

    @PostMapping("/invite")
    @ResponseStatus(HttpStatus.CREATED)
    public EnrollmentResponse invite(@RequestBody @Valid InviteEnrollmentRequest req) {
        return service.invite(req.coachId(), req.clientId());
    }

    @GetMapping("/{id}")
    public ResponseEntity <EnrollmentResponse> findById(@PathVariable UUID id) {
        Enrollment enrollment = service.getById(id);
        return ResponseEntity.ok(
                new EnrollmentResponse(
                        enrollment.getId(),
                        enrollment.getCoachId(),
                        enrollment.getClientId(),
                        enrollment.getStatus(),
                        enrollment.getCreatedAt(),
                        enrollment.getUpdatedAt()
                )
        );
    }

    @PostMapping("/{id}/accept")
    public EnrollmentResponse accept(@PathVariable UUID id) {
        return service.accept(id);
    }

    @PostMapping("/{id}/pause")
    public EnrollmentResponse pause(@PathVariable UUID id) {
        return service.pause(id);
    }

    @PostMapping("/{id}/cancel")
    public EnrollmentResponse cancel(@PathVariable UUID id) {
        return service.cancel(id);
    }
}