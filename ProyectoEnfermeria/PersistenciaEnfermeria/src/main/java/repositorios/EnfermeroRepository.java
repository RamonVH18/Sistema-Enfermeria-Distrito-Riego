package repositorios;

import entidades.Enfermero;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author Leonardo Flores Leyva - 252390
 */
public interface EnfermeroRepository extends JpaRepository<Enfermero, Integer>{
    public Optional<Enfermero> findByEmpleadoIdEmpleado(Integer idEmpleado);
}