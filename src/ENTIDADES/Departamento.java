package ENTIDADES;

import ENTIDADES_PERSONAS.Medico;
import java.util.ArrayList;

public class Departamento {
    private String nombre;
    private ArrayList<Medico> medicos;
    private ArrayList<Sala> salas;

    public Departamento(String nombre) {
        this.nombre = nombre;
        this.medicos = new ArrayList<>();
        this.salas = new ArrayList<>();
    }

    // Método para agregar un médico al departamento
    public void agregarMedico(Medico medico) {
        if (!medicos.contains(medico)) {
            medicos.add(medico);
            medico.setDepartamento(this); // Solo establece la referencia
        }
    }

    // Método para eliminar un médico del departamento
    public void eliminarMedico(Medico medico) {
        if (medicos.contains(medico)) {
            medicos.remove(medico);
            medico.setDepartamento(null);
        }
    }

    // Método para agregar una sala al departamento
    public void agregarSala(Sala sala) {
        salas.add(sala);
    }

    // Getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Medico> getMedicos() {
        return medicos;
    }

    public ArrayList<Sala> getSalas() {
        return salas;
    }
}