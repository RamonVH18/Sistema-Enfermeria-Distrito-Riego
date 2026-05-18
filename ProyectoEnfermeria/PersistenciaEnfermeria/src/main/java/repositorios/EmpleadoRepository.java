package repositorios;

import entidades.Empleado;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 *
 * @author Rodrigo Tovar Vidal
 * @author Leonardo Flores Leyva
 * @author Ramón Valencia Hernández
 * @author Isaac Eduardo Guerrero Ayón
 */
public interface EmpleadoRepository extends JpaRepository<Empleado, Integer> {

    @Query("SELECT e FROM Empleado e WHERE "
            + "LOWER(CONCAT(e.nombres, ' ', e.apellidoPaterno, ' ', e.apellidoMaterno)) LIKE LOWER(CONCAT('%', :texto, '%')) OR "
            + "LOWER(e.nombres) LIKE LOWER(CONCAT('%', :texto, '%')) OR "
            + "LOWER(e.apellidoPaterno) LIKE LOWER(CONCAT('%', :texto, '%')) OR "
            + "LOWER(e.apellidoMaterno) LIKE LOWER(CONCAT('%', :texto, '%'))")
    List<Empleado> findByNameFilter(@Param("texto") String filtro);

    @Query(value = "SELECT e.* FROM empleados e "
            + "LEFT JOIN expedientes_medicos ex ON ex.id_empleado = e.id_empleado "
            + "WHERE ex.id_expediente IS NULL",
            nativeQuery = true)
    List<Empleado> findEmpleadosSinExpediente();
}