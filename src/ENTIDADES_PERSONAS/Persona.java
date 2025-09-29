package ENTIDADES_PERSONAS;

import ENUMS.TipoSangre;
import java.time.LocalDate;
import java.time.Period;

public abstract class Persona {
    private String nombre;
    private TipoSangre tipoSangre; // Cambiado de String a TipoSangre
    private LocalDate fechaNacimiento;

    public Persona(String nombre, LocalDate fechaNacimiento, TipoSangre tipoSangre) {
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.tipoSangre = tipoSangre;
    }

    public Persona(String nombre, LocalDate fechaNacimiento, String tipoSangreStr) {
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.tipoSangre = TipoSangre.fromString(tipoSangreStr);
    }

    public int getEdad() {
        return Period.between(fechaNacimiento, LocalDate.now()).getYears();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public TipoSangre getTipoSangre() {
        return tipoSangre;
    }

    public void setTipoSangre(TipoSangre tipoSangre) {
        this.tipoSangre = tipoSangre;
    }

    public String getTipoSangreStr() {
        return tipoSangre.getSimbolo();
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public void procesarInformacion() {
        mostrarInformacion();
        validarDatos();
    }

    public abstract void mostrarInformacion();

    private void validarDatos() {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (fechaNacimiento == null || fechaNacimiento.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de nacimiento no es válida");
        }
        if (tipoSangre == null) {
            throw new IllegalArgumentException("El tipo de sangre no puede estar vacío");
        }
    }
}