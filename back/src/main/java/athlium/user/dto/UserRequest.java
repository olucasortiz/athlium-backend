package athlium.user.dto;

import athlium.user.model.UserRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record UserRequest(@NotBlank String name,
                          @NotBlank @Email String email,
                          @NotBlank String password,
                          @NotNull UserRole role) {
}
