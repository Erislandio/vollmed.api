package med.voll.api.models.medico;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Endereco {
    private String logradouro;
    private String bairro;
    private String cep;
    private String numero;
    private String complemento;
    private String cidade;
    private String uf;

    public Endereco(EnderecoRecord record) {
        this.logradouro = record.logradouro();
        this.bairro = record.bairro();
        this.cep = record.cep();
        this.numero = record.numero();
        this.complemento = record.complemento();
        this.cidade = record.cidade();
        this.uf = record.uf();
    }

    public void atualizar(EnderecoRecord record) {
        if(record.logradouro() != null) {
            this.logradouro = record.logradouro();
        }
        if(record.bairro() != null) {
            this.bairro = record.bairro();
        }
        if(record.cep() != null) {
            this.cep = record.cep();
        }
        if(record.numero() != null) {
            this.numero = record.numero();
        }
        if(record.complemento() != null) {
            this.complemento = record.complemento();
        }
        if(record.cidade() != null) {
            this.cidade = record.cidade();
        }
        if(record.uf() != null) {
            this.uf = record.uf();
        }
    }
}
