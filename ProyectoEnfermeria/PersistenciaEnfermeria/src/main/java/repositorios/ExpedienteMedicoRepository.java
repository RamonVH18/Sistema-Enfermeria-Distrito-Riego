package repositorios;

import entidades.ExpedienteMedico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/**
 *
 * @author Rodrigo Tovar Vidal
 * @author Leonardo Flores Leyva
 * @author Ramón Valencia Hernández
 * @author Isaac Eduardo Guerrero Ayón
 */
public interface ExpedienteMedicoRepository extends JpaRepository<ExpedienteMedico, Integer> {
    
    /**
     * Verifica si ya existe un expediente médico registrado con el mismo NSS.
     * Genera automáticamente una consulta eficiente (un SELECT EXISTS o similar en SQL).
     * 
     * @param nss El Número de Seguridad Social a comprobar.
     * @return true si ya existe, false en caso contrario.
     */
    public boolean existsByNumeroSeguridadSocial(String nss);

    /**
     * Verifica si el empleado ya tiene un expediente médico asociado.
     * Spring JPA navega automáticamente a través de la relación mapping de tu entidad
     * (asumiendo que en tu entidad 'ExpedienteMedico' el objeto se llama 'empleado' y tiene un 'id').
     * 
     * @param idEmpleado El ID del empleado a comprobar.
     * @return true si el empleado ya tiene expediente, false en caso contrario.
     */
    public boolean existsByEmpleadoId(Integer idEmpleado);
    
    public ExpedienteMedico findByEmpleadoId(Integer idEmpleado);
    
    public ExpedienteMedico findByNumeroSeguridadSocial(Integer numeroSeguridadSocial);
    
    @Query("SELECT e FROM ExpedienteMedico e JOIN Usuario u ON e.empleado = u.empleado WHERE u.email = :email")
    public ExpedienteMedico findByEmail(String email);
    
    @Query("SELECT e FROM ExpedienteMedico e  WHERE e.empleado.curp = :curp")
    public ExpedienteMedico findByCurp(String curp);
    
}