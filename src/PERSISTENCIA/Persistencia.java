package PERSISTENCIA;

import ENTIDADES.Cita;
import ENTIDADES.Sala;
import ENTIDADES_PERSONAS.Medico;
import ENTIDADES_PERSONAS.Paciente;
import java.util.List;

// Interfaz para definir el contrato de persistencia
public interface Persistencia {
    void guardarPacientes(List<Paciente> pacientes);
    List<Paciente> cargarPacientes();

    void guardarMedicos(List<Medico> medicos);
    List<Medico> cargarMedicos();

    void guardarSalas(List<Sala> salas);
    List<Sala> cargarSalas();

    void guardarCitas(List<Cita> citas);
    List<Cita> cargarCitas(List<Paciente> pacientes, List<Medico> medicos, List<Sala> salas);
}
