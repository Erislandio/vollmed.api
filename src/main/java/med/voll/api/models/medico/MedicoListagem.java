package med.voll.api.models.medico;

public record MedicoListagem(Long id, String nome, String email, String crm, EspecialidadeEnum especialidade) {
    public MedicoListagem(Medico medico) {
        this(medico.getId(), medico.getNome(), medico.getEmail(), medico.getCrm(), medico.getEspecialidade());
    }
}
