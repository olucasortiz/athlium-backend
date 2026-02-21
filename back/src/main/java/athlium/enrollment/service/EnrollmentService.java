package athlium.enrollment.service;

import athlium.enrollment.dto.EnrollmentResponse;
import athlium.enrollment.model.Enrollment;
import athlium.enrollment.repository.EnrollmentRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class EnrollmentService {

    private final EnrollmentRepository repo;

    public EnrollmentService(EnrollmentRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public EnrollmentResponse invite(UUID coachId, UUID clientId) {
        repo.findByCoachIdAndClientId(coachId, clientId).ifPresent(e -> {
            throw new IllegalStateException("Enrollment already exists");
        });

        Enrollment saved = repo.save(new Enrollment(coachId, clientId));
        return toResponse(saved);
    }

    @Transactional
    public EnrollmentResponse accept(UUID id) {
        Enrollment e = repo.findById(id).orElseThrow(() -> new IllegalStateException("Not found"));
        e.accept();
        return toResponse(e);
    }

    @Transactional
    public EnrollmentResponse pause(UUID id) {
        Enrollment e = repo.findById(id).orElseThrow(() -> new IllegalStateException("Not found"));
        e.pause();
        return toResponse(e);
    }

    @Transactional
    public EnrollmentResponse cancel(UUID id) {
        Enrollment e = repo.findById(id).orElseThrow(() -> new IllegalStateException("Not found"));
        e.cancel();
        return toResponse(e);
    }

    private EnrollmentResponse toResponse(Enrollment e) {
        return new EnrollmentResponse(
                e.getId(), e.getCoachId(), e.getClientId(),
                e.getStatus(), e.getCreatedAt(), e.getUpdatedAt()
        );
    }

    public Enrollment getById(UUID id) {
        return repo.findById(id).orElseThrow(() -> new EntityNotFoundException("Enrollment not found"));
    }
}