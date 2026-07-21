package sgcm.controller;

import sgcm.model.Paciente;
import sgcm.service.PacienteService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    @Autowired
    private PacienteService service;

    @GetMapping
    public List<Paciente> listarTodos() {
        return service.listarTodos();
    }

    @PostMapping
    public Paciente guardar(@RequestBody Paciente paciente) {
        return service.guardar(paciente);
    }
    @DeleteMapping("/{id}")
public void eliminar(@PathVariable Long id) {
    service.eliminar(id);
}
@PutMapping("/{id}")
public Paciente actualizar(
        @PathVariable Long id,
        @RequestBody Paciente paciente) {

    paciente.setId(id);

    return service.guardar(paciente);
}
@GetMapping("/prueba")
public String prueba() {
    return "FUNCIONA";
}
@GetMapping("/hola")
public String hola() {
    return "Hola SGCM";
}
}