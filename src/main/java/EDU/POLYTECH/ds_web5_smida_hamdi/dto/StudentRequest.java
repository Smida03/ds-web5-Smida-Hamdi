package EDU.POLYTECH.ds_web5_smida_hamdi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record StudentRequest(
        @NotBlank(message = "le prenom est obligatoire") String firstName,
        @NotBlank(message = "le nom est obligatoire") String lastName,
        @NotBlank(message = "l'email est obligatoire") @Email(message = "email invalide") String email,
        @NotNull(message = "classroomId est obligatoire") Long classroomId
) {
}
