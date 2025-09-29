package ENTIDADES_PERSONAS;

import ENTIDADES.HistoriaClinica;
import ENUMS.TipoSangre;
import EXCEPTIONS.ValidacionException;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import java.time.Year;

@Getter
@Setter
public class Paciente extends Persona {
    private HistoriaClinica historiaClinica;

    public Paciente(String nombre, LocalDate fechaNacimiento, TipoSangre tipoSangre, String dni) throws ValidacionException {
        super(nombre, fechaNacimiento, tipoSangre);
        validarDni(dni);
        this.historiaClinica = new HistoriaClinica("HC-" + dni + "-" + Year.now().getValue());
    }

    public Paciente(String nombre, LocalDate fechaNacimiento, String tipoSangreStr, String dni) throws ValidacionException {
        super(nombre, fechaNacimiento, tipoSangreStr);
        validarDni(dni);
        this.historiaClinica = new HistoriaClinica("HC-" + dni + "-" + Year.now().getValue());
    }

    private void validarDni(String dni) throws ValidacionException {
        if (dni == null || !dni.matches("\\d{7,8}")) {
            throw new ValidacionException("El DNI debe tener 7 u 8 dígitos numéricos.");
        }
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Paciente: " + getNombre() +
                ", Edad: " + getEdad() +
                ", Tipo de sangre: " + getTipoSangreStr() +
                ", ID Historia Clínica: " + historiaClinica.getIdHistoriaClinica());
    }
}