package ENTIDADES;

import EXCEPTIONS.CitaException;
import ENTIDADES_PERSONAS.Medico;
import ENTIDADES_PERSONAS.Paciente;
import ENUMS.EstadoCita;
import EXCEPTIONS.ValidacionException;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Cita {
    private Paciente paciente;
    private Medico medico;
    private Sala sala;
    private LocalDateTime fechaHora;
    private EstadoCita estado;

    // Lista estática para simular citas existentes
    private static List<Cita> citasExistentes = new ArrayList<>();

    public Cita(Paciente paciente, Medico medico, Sala sala, LocalDateTime fechaHora) {
        this.paciente = paciente;
        this.medico = medico;
        this.sala = sala;
        this.fechaHora = fechaHora;
        this.estado = EstadoCita.PROGRAMADA; // Estado inicial
    }

    // Método para validar disponibilidad de médico y sala
    public boolean validarDisponibilidad() throws CitaException {
        if (medico == null || sala == null || paciente == null) {
            throw new CitaException("Médico, sala o paciente no pueden ser nulos.");
        }

        // Validar que la cita no sea en el pasado
        if (fechaHora.isBefore(LocalDateTime.now())) {
            throw new CitaException("No se puede programar una cita en el pasado.");
        }

        // Validar que el médico no tenga otra cita a la misma hora
        for (Cita cita : citasExistentes) {
            if (cita.getMedico().equals(medico) && cita.getFechaHora().equals(fechaHora)) {
                throw new CitaException("El médico ya tiene una cita programada a esta hora.");
            }
        }

        // Validar que la sala no esté ocupada a la misma hora
        for (Cita cita : citasExistentes) {
            if (cita.getSala().equals(sala) && cita.getFechaHora().equals(fechaHora)) {
                throw new CitaException("La sala ya está ocupada a esta hora.");
            }
        }

        // Si pasa todas las validaciones, agregar la cita a la lista de citas existentes
        citasExistentes.add(this);
        return true;
    }

    // Método para validar que la especialidad del médico coincida con el tipo de sala
    public boolean validarEspecialidad() throws CitaException {
        if (medico == null || sala == null) {
            throw new CitaException("Médico o sala no pueden ser nulos.");
        }
        return medico.getEspecialidad().name().equalsIgnoreCase(sala.getTipo());
    }

    // Método para cambiar el estado de la cita
    public void cambiarEstado(EstadoCita nuevoEstado) {
        this.estado = nuevoEstado;
    }

    // Builder para Cita
    public static class CitaBuilder {
        private Paciente paciente;
        private Medico medico;
        private Sala sala;
        private LocalDateTime fechaHora;

        public CitaBuilder paciente(Paciente paciente) {
            this.paciente = paciente;
            return this;
        }

        public CitaBuilder medico(Medico medico) {
            this.medico = medico;
            return this;
        }

        public CitaBuilder sala(Sala sala) {
            this.sala = sala;
            return this;
        }

        public CitaBuilder fechaHora(LocalDateTime fechaHora) {
            this.fechaHora = fechaHora;
            return this;
        }

        public Cita build() throws ValidacionException {
            if (paciente == null || medico == null || sala == null || fechaHora == null) {
                throw new ValidacionException("Todos los campos de la cita son obligatorios.");
            }
            Cita cita = new Cita(paciente, medico, sala, fechaHora);
            return cita;
        }
    }
}
