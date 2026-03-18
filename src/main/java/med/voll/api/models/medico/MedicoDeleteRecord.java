package med.voll.api.models.medico;

import jakarta.validation.constraints.NotNull;

public record MedicoDeleteRecord(
        @NotNull(message = "Id é obrigatório") Long id
) {
}
