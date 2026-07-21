package sgcm.service;

import sgcm.model.Paciente;
import java.util.List;

public interface PacienteService {

    List<Paciente> listarTodos();

    Paciente guardar(Paciente paciente);

    void eliminar(Long id);
}
