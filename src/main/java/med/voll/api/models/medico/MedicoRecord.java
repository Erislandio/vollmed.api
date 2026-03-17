package med.voll.api.models.medico;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record MedicoRecord(
        @NotBlank(message = "Nome é obrigatório") String nome,
        @NotBlank(message = "Telefone é obrigatório") String telefone,
        @NotBlank(message = "Email é obrigatório") @Email(message = "Email inválido") String email,
        @NotBlank(message = "CRM é obrigatório") @Pattern(regexp = "\\d{4,6}") String crm,
        @NotNull(message = "Especialidade é obrigatória") EspecialidadeEnum especialidade,
        @NotNull(message = "Endereço é obrigatório") EnderecoRecord endereco) {
}
