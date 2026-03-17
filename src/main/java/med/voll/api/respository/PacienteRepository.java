package med.voll.api.respository;

import org.springframework.data.jpa.repository.JpaRepository;

import med.voll.api.models.paciente.Paciente;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {

}
