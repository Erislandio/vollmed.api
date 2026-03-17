package med.voll.api.models.medico;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record EnderecoRecord(
        @NotBlank(message = "Logradouro é obrigatório") String logradouro,
        @NotBlank(message = "Bairro é obrigatório") String bairro,
        @NotBlank(message = "CEP é obrigatório") @Pattern(regexp = "\\d{8}") String cep,
        @NotBlank(message = "Número é obrigatório") String numero,
        String complemento,
        @NotBlank(message = "Cidade é obrigatória") String cidade,
        @NotBlank(message = "UF é obrigatória") @Pattern(regexp = "[A-Z]{2}") String uf) {

}
