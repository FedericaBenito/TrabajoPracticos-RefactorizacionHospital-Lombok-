import ENTIDADES.Departamento;
import java.util.ArrayList;

public class Hospital {
    private String nombre;
    private ArrayList<Departamento> departamentos;

    public Hospital(String nombre) {
        this.nombre = nombre;
        this.departamentos = new ArrayList<>();
    }

    public void agregarDepartamento(Departamento departamento) {
        departamentos.add(departamento);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Departamento> getDepartamentos() {
        return departamentos;
    }
}