package med.voll.api.models.paciente;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import med.voll.api.models.medico.Endereco;

@Table(name = "pacientes")
@Entity(name = "Paciente")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Paciente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String email;
    private String telefone;
    private String cpf;
    private Endereco endereco;

    public Paciente(PacienteRecord record) {
        this.nome = record.nome();
        this.email = record.email();
        this.telefone = record.telefone();
        this.cpf = record.cpf();
        this.endereco = new Endereco(record.endereco());
    }

    public void atualizar(PacienteAtualizarRecord record) {
        if (record.nome() != null) {
            this.nome = record.nome();
        }
        if (record.email() != null) {
            this.email = record.email();
        }
        if (record.telefone() != null) {
            this.telefone = record.telefone();
        }
        if (record.endereco() != null) {
            this.endereco.atualizar(record.endereco());
        }
    }
}
