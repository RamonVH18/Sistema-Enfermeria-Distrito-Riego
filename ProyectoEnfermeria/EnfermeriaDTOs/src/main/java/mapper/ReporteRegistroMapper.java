package mapper;

import dtos.ReporteRegistroDTO;
import entidades.Departamento;
import entidades.Empleado;
import entidades.ExpedienteMedico;
import entidades.RegistroMedico;
import java.time.LocalDate;
import java.time.Period;

/**
 *
 * @author Rodrigo Tovar Vidal
 * @author Leonardo Flores Leyva
 * @author Ramón Valencia Hernández
 * @author Isaac Eduardo Guerrero Ayón
 */
public class ReporteRegistroMapper {

    public static ReporteRegistroDTO toDTO(RegistroMedico entity) {
        // DTO a entregar
        ReporteRegistroDTO dto = new ReporteRegistroDTO();
        // Expediente médico del empleado
        ExpedienteMedico expediente = entity.getExpedienteMedico();
        // El empleado
        Empleado empleado = (expediente == null || expediente.getEmpleado() == null) ? new Empleado() : expediente.getEmpleado();

        // Información personal del empleado
        dto.setNombre(empleado.getNombreCompleto());

        Departamento departamento = empleado.getDepartamento();
        dto.setDepartamento((departamento == null) ? null : departamento.getNombre());

        dto.setSexo(empleado.getGenero().toString());

        LocalDate fechaNacimiento = empleado.getFechaNacimiento();
        dto.setEdad(Period.between((fechaNacimiento == null) ? LocalDate.now() : fechaNacimiento, LocalDate.now()).getYears());

        String nss = (expediente == null) ? null : expediente.getNumeroSeguridadSocial();
        dto.setNss(nss);

        // Información del registro médico del empleado
        dto.setFechaRegistro(entity.getFechaCreacion());
        dto.setAltura(entity.getAltura());
        dto.setPeso(entity.getPeso());
        dto.setPresionSistolica(entity.getPresionSistolica());
        dto.setPresionDiatolica(entity.getPresionDiatolica());
        dto.setGlucosa(entity.getGlucosa());
        dto.setOxigenacion(entity.getOxigenacion());
        dto.setFrecuenciaCardiaca(entity.getFrecuenciaCardiaca());
        dto.setTemperatura(entity.getTemperatura());

        return dto;
    }
}
