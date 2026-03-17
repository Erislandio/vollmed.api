package med.voll.api.respository;

import org.springframework.data.jpa.repository.JpaRepository;

import med.voll.api.models.medico.Medico;

public interface MedicoRepository extends JpaRepository<Medico, Long> {

}
