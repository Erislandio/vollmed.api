package med.voll.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import med.voll.api.models.medico.Medico;
import med.voll.api.models.medico.MedicoDeleteRecord;
import med.voll.api.models.medico.MedicoListagem;
import med.voll.api.models.medico.MedicoRecord;
import med.voll.api.models.medico.MedicoUpdateRecord;
import med.voll.api.respository.MedicoRepository;

@RestController
@RequestMapping("medicos")
@ResponseBody
public class MedicoController {

    @Autowired
    private MedicoRepository repository;

    @PostMapping
    @Transactional
    public void create(@RequestBody @Valid MedicoRecord entity) {
        repository.save(new Medico(entity));
    }

    @GetMapping
    public Page<MedicoListagem> findAll(@PageableDefault(size = 10, sort = { "nome", "crm" }) Pageable paginacao) {
        return repository.findAll(paginacao).map(MedicoListagem::new);
    }

    @PutMapping
    @Transactional
    public void update(@RequestBody @Valid MedicoUpdateRecord entity) {
        var medico = repository.getReferenceById(entity.id());
        medico.atualizar(entity);      
        repository.save(medico);           
    }

    @DeleteMapping
    @Transactional
    public void delete(@RequestBody @Valid MedicoDeleteRecord entity) {
        repository.deleteById(entity.id());
    }
}
