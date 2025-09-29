package MANAGER;

import ENTIDADES.Cita;
import SERVICIOS.CitaService;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

// Clase para gestionar las citas médicas, implementa CitaService
public class CitaManager implements CitaService {
    private ConcurrentHashMap<String, Cita> citasPorPaciente; // Mapa de citas por paciente
    private ConcurrentHashMap<String, Cita> citasPorMedico; // Mapa de citas por médico
    private ConcurrentHashMap<Integer, Cita> citasPorSala; // Mapa de citas por sala

    // Constructor de CitaManager
    public CitaManager(List<Cita> citas) {
        citasPorPaciente = new ConcurrentHashMap<>();
        citasPorMedico = new ConcurrentHashMap<>();
        citasPorSala = new ConcurrentHashMap<>();

        // Agregar citas a los mapas
        for (Cita cita : citas) {
            citasPorPaciente.put(cita.getPaciente().getHistoriaClinica().getIdHistoriaClinica(), cita);
            citasPorMedico.put(cita.getMedico().getNombre(), cita);
            citasPorSala.put(cita.getSala().getNumero(), cita);
        }
    }

    // Implementación de los métodos de CitaService
    @Override
    public Cita buscarPorPaciente(String idHistoriaClinica) {
        return citasPorPaciente.get(idHistoriaClinica);
    }

    @Override
    public Cita buscarPorMedico(String nombreMedico) {
        return citasPorMedico.get(nombreMedico);
    }

    @Override
    public Cita buscarPorSala(int numeroSala) {
        return citasPorSala.get(numeroSala);
    }

    @Override
    public List<Cita> buscarPorEspecialidad(String especialidad) {
        return citasPorMedico.values().stream()
                .filter(cita -> cita.getMedico().getEspecialidad().name().equalsIgnoreCase(especialidad))
                .collect(Collectors.toList());
    }
}
