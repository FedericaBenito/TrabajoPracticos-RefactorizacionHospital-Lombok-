package ENTIDADES_PERSONAS;

import ENTIDADES.Departamento;
import ENUMS.Especialidad;
import ENUMS.TipoSangre;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
public class Medico extends Persona {
    private Especialidad especialidad;
    private Departamento departamento;

    public Medico(String nombre, LocalDate fechaNacimiento, TipoSangre tipoSangre, Especialidad especialidad) {
        super(nombre, fechaNacimiento, tipoSangre);
        this.especialidad = especialidad;
    }

    public Medico(String nombre, LocalDate fechaNacimiento, String tipoSangreStr, Especialidad especialidad) {
        super(nombre, fechaNacimiento, tipoSangreStr);
        this.especialidad = especialidad;
    }

    // Método simplificado - solo actualiza la referencia
    public void setDepartamento(Departamento departamento) {
        this.departamento = departamento;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Médico: " + getNombre() +
                ", Edad: " + getEdad() +
                ", Tipo de sangre: " + getTipoSangreStr() +
                ", Especialidad: " + especialidad.getNombre());
    }
}