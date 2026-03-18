package med.voll.api.models.paciente;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import med.voll.api.models.medico.EnderecoRecord;

public record PacienteAtualizarRecord(
        @NotNull(message = "ID é obrigatório") Long id,
        @NotBlank(message = "Nome é obrigatório") String nome,
        @NotBlank(message = "Email é obrigatório") @Email(message = "Email inválido") String email,
        @NotBlank(message = "Telefone é obrigatório") String telefone,
        @NotNull(message = "Endereço é obrigatório") EnderecoRecord endereco) {
}
