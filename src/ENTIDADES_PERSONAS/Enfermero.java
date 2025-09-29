package ENTIDADES_PERSONAS;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
public class Enfermero extends Persona {
    private String area;

    public Enfermero(String nombre, LocalDate fechaNacimiento, String tipoSangre, String area) {
        super(nombre, fechaNacimiento, tipoSangre);
        this.area = area;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Enfermero: " + getNombre() + ", Edad: " + getEdad() +
                ", Tipo de sangre: " + getTipoSangre() +
                ", Área: " + area);
    }
}
