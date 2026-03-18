package med.voll.api.models.medico;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity(name = "Medico")
@Table(name = "medicos")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Medico {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String email;
    private String crm;
    private String telefone;

    @Enumerated(EnumType.STRING)
    private EspecialidadeEnum especialidade;

    @Embedded
    private Endereco endereco;

    public Medico(MedicoRecord entity) {
        this.nome = entity.nome();
        this.email = entity.email();
        this.crm = entity.crm();
        this.telefone = entity.telefone();
        this.especialidade = entity.especialidade();
        this.endereco = new Endereco(entity.endereco());
    }

    public void atualizar(MedicoUpdateRecord entity) {
        if(entity.nome() != null) {
            this.nome = entity.nome();
        }
        if(entity.email() != null) {
            this.email = entity.email();
        }
        if(entity.telefone() != null) {
            this.telefone = entity.telefone();
        }
        if(entity.endereco() != null) {
            this.endereco.atualizar(entity.endereco());
        }
    }
}
