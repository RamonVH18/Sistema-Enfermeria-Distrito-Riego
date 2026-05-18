package interfaces;

import dtos.EmpleadoDTO;
import jakarta.validation.Valid;
import java.util.List;
import response.EmpleadoOptionResponse;

/**
 *
 * @author Rodrigo Tovar Vidal
 * @author Leonardo Flores Leyva
 * @author Ramón Valencia Hernández
 * @author Isaac Eduardo Guerrero Ayón
 */
public interface IServicioEmpleado {
    public List<EmpleadoOptionResponse> obtenerEmpleados();
    public List<EmpleadoOptionResponse> obtenerEmpleadosPorNombre(@Valid String filtroNombre);
    public List<EmpleadoDTO> obtenerPacientesHistorial();
    public List<EmpleadoDTO> obtenerTodosPacientes();   
}