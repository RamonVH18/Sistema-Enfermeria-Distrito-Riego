package repositorios;

import entidades.Enfermero;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author Rodrigo Tovar Vidal
 * @author Leonardo Flores Leyva
 * @author Ramón Valencia Hernández
 * @author Isaac Eduardo Guerrero Ayón
 */
public interface EnfermeroRepository extends JpaRepository<Enfermero, Integer>{
    public Optional<Enfermero> findByEmpleadoIdEmpleado(Integer idEmpleado);
}