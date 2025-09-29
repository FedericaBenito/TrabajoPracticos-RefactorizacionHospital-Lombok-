import ENTIDADES.Cita;
import ENTIDADES.Sala;
import ENTIDADES.Departamento;
import ENTIDADES_PERSONAS.Enfermero;
import ENTIDADES_PERSONAS.Medico;
import ENTIDADES_PERSONAS.Paciente;
import ENUMS.Especialidad;
import ENUMS.EstadoCita;
import ENUMS.TipoSangre;
import EXCEPTIONS.CitaException;
import EXCEPTIONS.ValidacionException;
import MANAGER.CitaManager;
import PERSISTENCIA.Persistencia;
import PERSISTENCIA.PersistenciaCSV;
import SERVICIOS.CitaService;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            // Crear un hospital
            Hospital hospital = new Hospital("Hospital General");

            // Crear departamentos
            Departamento cardiologia = new Departamento("Cardiología");
            Departamento pediatria = new Departamento("Pediatría");

            // Agregar departamentos al hospital
            hospital.agregarDepartamento(cardiologia);
            hospital.agregarDepartamento(pediatria);

            // Crear médicos
            Medico medico1 = new Medico("Dr. López", LocalDate.of(1978, 5, 15), TipoSangre.O_POSITIVO, Especialidad.CARDIOLOGIA);
            Medico medico2 = new Medico("Dra. Martínez", LocalDate.of(1985, 8, 20), TipoSangre.A_NEGATIVO, Especialidad.PEDIATRIA);

            // Agregar médicos a los departamentos
            cardiologia.agregarMedico(medico1);
            pediatria.agregarMedico(medico2);

            // Crear salas
            Sala sala1 = new Sala(101, "Cardiología");
            Sala sala2 = new Sala(102, "Pediatría");

            // Agregar salas a los departamentos
            cardiologia.agregarSala(sala1);
            pediatria.agregarSala(sala2);

            // Crear pacientes
            Paciente paciente1 = new Paciente("Ana García", LocalDate.of(1993, 3, 10), TipoSangre.AB_POSITIVO, "12345678");
            Paciente paciente2 = new Paciente("Luis Pérez", LocalDate.of(2013, 7, 25), TipoSangre.B_POSITIVO, "87654321");

            // Agregar información a las historias clínicas
            paciente1.getHistoriaClinica().agregarDiagnostico("Hipertensión");
            paciente1.getHistoriaClinica().agregarTratamiento("Medicación para presión alta");
            paciente1.getHistoriaClinica().agregarAlergia("Penicilina");

            paciente2.getHistoriaClinica().agregarDiagnostico("Alergias");
            paciente2.getHistoriaClinica().agregarTratamiento("Antihistamínicos");
            paciente2.getHistoriaClinica().agregarAlergia("Polen");

            // Crear citas usando el Builder
            List<Cita> citas = new ArrayList<>();
            try {
                Cita cita1 = new Cita.CitaBuilder()
                        .paciente(paciente1)
                        .medico(medico1)
                        .sala(sala1)
                        .fechaHora(LocalDateTime.now().plusDays(1))
                        .build();

                Cita cita2 = new Cita.CitaBuilder()
                        .paciente(paciente2)
                        .medico(medico2)
                        .sala(sala2)
                        .fechaHora(LocalDateTime.now().plusDays(2))
                        .build();

                // Validar citas
                System.out.println("Validando citas...");

                if (!cita1.validarDisponibilidad()) {
                    throw new CitaException("La sala o médico no están disponibles para la cita 1");
                }
                if (!cita1.validarEspecialidad()) {
                    throw new CitaException("La especialidad del médico no coincide con la sala para la cita 1");
                }
                if (!cita2.validarDisponibilidad()) {
                    throw new CitaException("La sala o médico no están disponibles para la cita 2");
                }
                if (!cita2.validarEspecialidad()) {
                    throw new CitaException("La especialidad del médico no coincide con la sala para la cita 2");
                }

                System.out.println("Todas las citas fueron validadas correctamente!");

                // Cambiar el estado de una cita
                cita1.cambiarEstado(EstadoCita.COMPLETADA);
                cita2.cambiarEstado(EstadoCita.PROGRAMADA);

                // Agregar a la lista de citas
                citas.add(cita1);
                citas.add(cita2);

            } catch (ValidacionException e) {
                System.err.println("Error de validación: " + e.getMessage());
            } catch (CitaException e) {
                System.err.println("Error en la cita: " + e.getMessage());
            }

            // Lista de pacientes, médicos y salas
            List<Paciente> pacientes = List.of(paciente1, paciente2);
            List<Medico> medicos = List.of(medico1, medico2);
            List<Sala> salas = List.of(sala1, sala2);

            // Persistencia
            System.out.println("Guardando datos en archivos CSV...");
            Persistencia persistencia = new PersistenciaCSV();
            persistencia.guardarPacientes(pacientes);
            persistencia.guardarMedicos(medicos);
            persistencia.guardarSalas(salas);
            persistencia.guardarCitas(citas);

            // Cargar datos - CON MANEJO DE ERRORES
            System.out.println("Cargando datos desde archivos CSV...");
            List<Paciente> pacientesCargados;
            List<Medico> medicosCargados;
            List<Sala> salasCargadas;
            List<Cita> citasCargadas;

            try {
                pacientesCargados = persistencia.cargarPacientes();
                medicosCargados = persistencia.cargarMedicos();
                salasCargadas = persistencia.cargarSalas();
                citasCargadas = persistencia.cargarCitas(pacientesCargados, medicosCargados, salasCargadas);

                System.out.println("Datos cargados correctamente:");
                System.out.println("- Pacientes: " + pacientesCargados.size());
                System.out.println("- Médicos: " + medicosCargados.size());
                System.out.println("- Salas: " + salasCargadas.size());
                System.out.println("- Citas: " + citasCargadas.size());

            } catch (Exception e) {
                System.out.println("Error al cargar datos, usando datos de prueba...");
                System.out.println("Mensaje de error: " + e.getMessage());

                // Usar los datos originales en lugar de cargarlos
                pacientesCargados = pacientes;
                medicosCargados = medicos;
                salasCargadas = salas;
                citasCargadas = citas;

                System.out.println("Usando datos de prueba:");
                System.out.println("- Pacientes: " + pacientesCargados.size());
                System.out.println("- Médicos: " + medicosCargados.size());
                System.out.println("- Salas: " + salasCargadas.size());
                System.out.println("- Citas: " + citasCargadas.size());
            }

            // Crear CitaService
            CitaService citaService = new CitaManager(citasCargadas);

            // Buscar citas
            System.out.println("\n=== BÚSQUEDA DE CITAS ===");

            // Buscar por paciente
            String idHistoriaPaciente1 = paciente1.getHistoriaClinica().getIdHistoriaClinica();
            Cita citaPaciente = citaService.buscarPorPaciente(idHistoriaPaciente1);
            if (citaPaciente != null) {
                System.out.println("✓ Cita encontrada para el paciente " + paciente1.getNombre() +
                        " con el médico " + citaPaciente.getMedico().getNombre());
            } else {
                System.out.println("✗ No se encontró cita para el paciente " + paciente1.getNombre());
            }

            // Buscar por médico
            Cita citaMedico = citaService.buscarPorMedico("Dr. López");
            if (citaMedico != null) {
                System.out.println("✓ Cita encontrada para el médico Dr. López con el paciente " +
                        citaMedico.getPaciente().getNombre());
            } else {
                System.out.println("✗ No se encontró cita para el médico Dr. López");
            }

            // Buscar por sala
            Cita citaSala = citaService.buscarPorSala(101);
            if (citaSala != null) {
                System.out.println("✓ Cita encontrada en sala 101 para el paciente " +
                        citaSala.getPaciente().getNombre());
            } else {
                System.out.println("✗ No se encontró cita en la sala 101");
            }

            // Buscar por especialidad
            List<Cita> citasCardio = citaService.buscarPorEspecialidad("CARDIOLOGIA");
            System.out.println("✓ Citas de Cardiología encontradas: " + citasCardio.size());
            for (Cita c : citasCardio) {
                System.out.println("  - " + c.getPaciente().getNombre() + " con " + c.getMedico().getNombre());
            }

            // Mostrar información de pacientes y médicos
            System.out.println("\n=== INFORMACIÓN DE PERSONAS ===");
            paciente1.procesarInformacion();
            paciente2.procesarInformacion();
            medico1.mostrarInformacion();
            medico2.mostrarInformacion();

            // Mostrar información del hospital
            System.out.println("\n=== INFORMACIÓN DEL HOSPITAL ===");
            System.out.println("Hospital: " + hospital.getNombre());
            System.out.println("Departamentos:");
            for (Departamento depto : hospital.getDepartamentos()) {
                System.out.println("- " + depto.getNombre());
                System.out.println("  Médicos:");
                for (Medico medico : depto.getMedicos()) {
                    System.out.println("  - " + medico.getNombre() + " (" + medico.getEspecialidad() + ")");
                }
                System.out.println("  Salas:");
                for (Sala sala : depto.getSalas()) {
                    System.out.println("  - Sala " + sala.getNumero() + " (" + sala.getTipo() + ")");
                }
            }

            System.out.println("\n=== ESTADO DE LAS CITAS ===");
            for (Cita cita : citasCargadas) {
                System.out.println("Cita: " + cita.getPaciente().getNombre() +
                        " con " + cita.getMedico().getNombre() +
                        " - Estado: " + cita.getEstado());
            }

            System.out.println("\n=== PROGRAMA COMPLETADO EXITOSAMENTE ===");

        } catch (Exception e) {
            System.err.println("Error inesperado: " + e.getMessage());
            e.printStackTrace();
        }
    }
}