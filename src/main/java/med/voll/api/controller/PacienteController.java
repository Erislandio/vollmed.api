package med.voll.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import med.voll.api.models.paciente.Paciente;
import med.voll.api.models.paciente.PacienteAtualizarRecord;
import med.voll.api.models.paciente.PacienteListagem;
import med.voll.api.models.paciente.PacienteRecord;
import med.voll.api.respository.PacienteRepository;

@RestController
@RequestMapping("pacientes")
@ResponseBody
public class PacienteController {
    
    @Autowired
    private PacienteRepository repository;

    @PostMapping
    public void create(@RequestBody @Valid PacienteRecord entity) {
        repository.save(new Paciente(entity));
    }

    @SuppressWarnings("null")
    @GetMapping
    public Page<PacienteListagem> findAll(@PageableDefault(size = 10, sort = {"nome", "cpf"}) Pageable paginacao) {
        return repository.findAll(paginacao).map(PacienteListagem::new);
    }

    @PutMapping
    @Transactional
    public void update(@RequestBody @Valid PacienteAtualizarRecord entity) {
        var paciente = repository.getReferenceById(entity.id());
        paciente.atualizar(entity);
    }
    
    @DeleteMapping
    @Transactional
    public void delete(@RequestBody @Valid PacienteAtualizarRecord entity) {
        repository.deleteById(entity.id());
    }
}
