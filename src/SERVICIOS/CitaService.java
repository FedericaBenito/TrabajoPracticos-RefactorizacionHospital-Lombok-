package SERVICIOS;

import ENTIDADES.Cita;
import java.util.List;

// Interfaz para definir el contrato específico de servicios de citas
public interface CitaService {
    Cita buscarPorPaciente(String idHistoriaClinica);
    Cita buscarPorMedico(String nombreMedico);
    Cita buscarPorSala(int numeroSala);
    List<Cita> buscarPorEspecialidad(String especialidad);
}
