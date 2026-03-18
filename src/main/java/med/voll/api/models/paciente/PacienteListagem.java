package med.voll.api.models.paciente;

public record PacienteListagem(Long id, String nome, String email, String telefone, String cpf) {
    public PacienteListagem(Paciente paciente) {
        this(paciente.getId(), paciente.getNome(), paciente.getEmail(), paciente.getTelefone(), paciente.getCpf());
    }
}
