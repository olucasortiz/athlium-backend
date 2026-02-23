package athlium.user.service;

import athlium.shared.exception.NotFoundException;
import athlium.user.dto.UserRequest;
import athlium.user.dto.UserResponse;
import athlium.user.model.User;
import athlium.user.repository.UserRepository;
import athlium.shared.exception.ConflictException;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    public UserResponse createUser(UserRequest req) {
        userRepository.findByEmail(req.email().toLowerCase()).ifPresent(u -> {throw new ConflictException("User already exists");});
        User user = new User(req.name(),req.email(),encoder.encode(req.password()),req.role());
        User saved = userRepository.save(user);
        return toResponse(saved);
    }

    public UserResponse getById(UUID id) {
        User user = userRepository.findById(id).orElseThrow(() -> new NotFoundException("User not found"));
        return UserResponse.from(user);
    }

    public UserResponse toResponse(User user) {
        return new UserResponse(user.getId(), user.getName(), user.getEmail(), user.getRole(),user.isActive(), user.getCreatedAt(), user.getUpdatedAt());
    }

}
