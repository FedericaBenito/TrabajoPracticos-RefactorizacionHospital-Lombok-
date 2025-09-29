package PERSISTENCIA;

import ENTIDADES.Cita;
import ENTIDADES.Sala;
import ENTIDADES_PERSONAS.Medico;
import ENTIDADES_PERSONAS.Paciente;
import ENUMS.Especialidad;
import ENUMS.EstadoCita;
import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class PersistenciaCSV implements Persistencia {

    private String archivoPacientes = "pacientes.csv";
    private String archivoMedicos = "medicos.csv";
    private String archivoSalas = "salas.csv";
    private String archivoCitas = "citas.csv";

    @Override
    public void guardarPacientes(List<Paciente> pacientes) {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter(archivoPacientes));

            for (Paciente p : pacientes) {
                String linea = p.getNombre() + "," +
                        p.getFechaNacimiento() + "," +
                        p.getTipoSangre() + "," +
                        p.getHistoriaClinica().getIdHistoriaClinica() + "," +
                        String.join("|", p.getHistoriaClinica().getDiagnosticos()) + "," +
                        String.join("|", p.getHistoriaClinica().getTratamientos()) + "," +
                        String.join("|", p.getHistoriaClinica().getAlergias());
                writer.println(linea);
            }

            writer.close();
            System.out.println("Pacientes guardados en " + archivoPacientes);
        } catch (IOException e) {
            System.out.println("Error al guardar pacientes: " + e.getMessage());
        }
    }

    @Override
    public List<Paciente> cargarPacientes() {
        List<Paciente> listaPacientes = new ArrayList<>();

        try {
            BufferedReader reader = new BufferedReader(new FileReader(archivoPacientes));
            String linea;

            while ((linea = reader.readLine()) != null) {
                try {
                    String[] datos = linea.split(",", -1); // -1 para mantener campos vacíos

                    if (datos.length >= 7) {
                        // Sacar el DNI del ID de historia clinica
                        String idHistoria = datos[3];
                        String[] partes = idHistoria.split("-");
                        String dni = "00000000";
                        if (partes.length > 1) {
                            dni = partes[1];
                        }

                        LocalDate fechaNac = LocalDate.parse(datos[1]);

                        Paciente paciente = new Paciente(datos[0], fechaNac, datos[2], dni);

                        // Diagnosticos
                        if (!datos[4].isEmpty()) {
                            String[] diag = datos[4].split("\\|");
                            for (String d : diag) {
                                paciente.getHistoriaClinica().agregarDiagnostico(d);
                            }
                        }

                        // Tratamientos
                        if (!datos[5].isEmpty()) {
                            String[] trat = datos[5].split("\\|");
                            for (String t : trat) {
                                paciente.getHistoriaClinica().agregarTratamiento(t);
                            }
                        }

                        // Alergias
                        if (!datos[6].isEmpty()) {
                            String[] aler = datos[6].split("\\|");
                            for (String a : aler) {
                                paciente.getHistoriaClinica().agregarAlergia(a);
                            }
                        }

                        listaPacientes.add(paciente);
                    }

                } catch (Exception e) {
                    System.out.println("Error con un paciente: " + e.getMessage());
                }
            }

            reader.close();
            System.out.println("Pacientes cargados: " + listaPacientes.size());
        } catch (IOException e) {
            System.out.println("Error al cargar pacientes: " + e.getMessage());
        }

        return listaPacientes;
    }

    @Override
    public void guardarMedicos(List<Medico> medicos) {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter(archivoMedicos));

            for (Medico m : medicos) {
                String linea = m.getNombre() + "," +
                        m.getFechaNacimiento() + "," +
                        m.getTipoSangre() + "," +
                        m.getEspecialidad().name();
                writer.println(linea);
            }

            writer.close();
            System.out.println("Médicos guardados en " + archivoMedicos);
        } catch (IOException e) {
            System.out.println("Error al guardar médicos: " + e.getMessage());
        }
    }

    @Override
    public List<Medico> cargarMedicos() {
        List<Medico> listaMedicos = new ArrayList<>();

        try {
            BufferedReader reader = new BufferedReader(new FileReader(archivoMedicos));
            String linea;

            while ((linea = reader.readLine()) != null) {
                try {
                    String[] datos = linea.split(",");

                    if (datos.length >= 4) {
                        LocalDate fechaNac = LocalDate.parse(datos[1]);
                        Especialidad esp = Especialidad.valueOf(datos[3]);

                        Medico medico = new Medico(datos[0], fechaNac, datos[2], esp);
                        listaMedicos.add(medico);
                    }

                } catch (Exception e) {
                    System.out.println("Error con un médico: " + e.getMessage());
                }
            }

            reader.close();
            System.out.println("Médicos cargados: " + listaMedicos.size());
        } catch (IOException e) {
            System.out.println("Error al cargar médicos: " + e.getMessage());
        }

        return listaMedicos;
    }

    @Override
    public void guardarSalas(List<Sala> salas) {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter(archivoSalas));

            for (Sala s : salas) {
                String linea = s.getNumero() + "," + s.getTipo();
                writer.println(linea);
            }

            writer.close();
            System.out.println("Salas guardadas en " + archivoSalas);
        } catch (IOException e) {
            System.out.println("Error al guardar salas: " + e.getMessage());
        }
    }

    @Override
    public List<Sala> cargarSalas() {
        List<Sala> listaSalas = new ArrayList<>();

        try {
            BufferedReader reader = new BufferedReader(new FileReader(archivoSalas));
            String linea;

            while ((linea = reader.readLine()) != null) {
                try {
                    String[] datos = linea.split(",");

                    if (datos.length >= 2) {
                        int numero = Integer.parseInt(datos[0]);
                        Sala sala = new Sala(numero, datos[1]);
                        listaSalas.add(sala);
                    }

                } catch (Exception e) {
                    System.out.println("Error con una sala: " + e.getMessage());
                }
            }

            reader.close();
            System.out.println("Salas cargadas: " + listaSalas.size());
        } catch (IOException e) {
            System.out.println("Error al cargar salas: " + e.getMessage());
        }

        return listaSalas;
    }

    @Override
    public void guardarCitas(List<Cita> citas) {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter(archivoCitas));
            DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

            for (Cita c : citas) {
                String linea = c.getPaciente().getHistoriaClinica().getIdHistoriaClinica() + "," +
                        c.getMedico().getNombre() + "," +
                        c.getSala().getNumero() + "," +
                        c.getFechaHora().format(formatoFecha) + "," +
                        c.getEstado().name();
                writer.println(linea);
            }

            writer.close();
            System.out.println("Citas guardadas en " + archivoCitas);
        } catch (IOException e) {
            System.out.println("Error al guardar citas: " + e.getMessage());
        }
    }

    @Override
    public List<Cita> cargarCitas(List<Paciente> pacientes, List<Medico> medicos, List<Sala> salas) {
        List<Cita> listaCitas = new ArrayList<>();

        try {
            BufferedReader reader = new BufferedReader(new FileReader(archivoCitas));
            String linea;
            DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

            while ((linea = reader.readLine()) != null) {
                try {
                    String[] datos = linea.split(",");

                    if (datos.length >= 5) {
                        String idHistoria = datos[0];
                        String nombreMedico = datos[1];
                        int numeroSala = Integer.parseInt(datos[2]);
                        LocalDateTime fechaHora = LocalDateTime.parse(datos[3], formatoFecha);
                        EstadoCita estado = EstadoCita.valueOf(datos[4]);

                        // Buscar el paciente
                        Paciente pacienteEncontrado = null;
                        for (Paciente p : pacientes) {
                            if (p.getHistoriaClinica().getIdHistoriaClinica().equals(idHistoria)) {
                                pacienteEncontrado = p;
                                break;
                            }
                        }

                        // Buscar el médico
                        Medico medicoEncontrado = null;
                        for (Medico m : medicos) {
                            if (m.getNombre().equals(nombreMedico)) {
                                medicoEncontrado = m;
                                break;
                            }
                        }

                        // Buscar la sala
                        Sala salaEncontrada = null;
                        for (Sala s : salas) {
                            if (s.getNumero() == numeroSala) {
                                salaEncontrada = s;
                                break;
                            }
                        }

                        if (pacienteEncontrado != null && medicoEncontrado != null && salaEncontrada != null) {
                            Cita cita = new Cita(pacienteEncontrado, medicoEncontrado, salaEncontrada, fechaHora);
                            cita.setEstado(estado);
                            listaCitas.add(cita);
                        }
                    }

                } catch (Exception e) {
                    System.out.println("Error con una cita: " + e.getMessage());
                }
            }

            reader.close();
            System.out.println("Citas cargadas: " + listaCitas.size());
        } catch (IOException e) {
            System.out.println("Error al cargar citas: " + e.getMessage());
        }

        return listaCitas;
    }
}