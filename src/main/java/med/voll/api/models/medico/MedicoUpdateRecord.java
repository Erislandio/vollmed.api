package med.voll.api.models.medico;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record MedicoUpdateRecord(
        @NotNull(message = "Id é obrigatório") Long id,
        @NotBlank(message = "Nome é obrigatório") String nome,
        @NotBlank(message = "Telefone é obrigatório") String telefone,
        @NotBlank(message = "Email é obrigatório") @Email(message = "Email inválido") String email,
        @NotNull(message = "Endereço é obrigatório") EnderecoRecord endereco
) {
}
