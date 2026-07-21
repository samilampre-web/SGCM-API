package sgcm.service;

import sgcm.model.Paciente;
import sgcm.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteServiceImpl implements PacienteService {

    @Autowired
    private PacienteRepository repository;

    @Override
    public List<Paciente> listarTodos() {
        return repository.findAll();
    }

    @Override
    public Paciente guardar(Paciente paciente) {
        return repository.save(paciente);
    }
    
    @Override
public void eliminar(Long id) {
    repository.deleteById(id);
}
}