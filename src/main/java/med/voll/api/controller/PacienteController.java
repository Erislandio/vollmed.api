package med.voll.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import med.voll.api.models.paciente.Paciente;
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

}
