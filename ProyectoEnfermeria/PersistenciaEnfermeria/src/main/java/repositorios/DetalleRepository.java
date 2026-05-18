package repositorios;

import entidades.Detalle;
import enums.CategoriaDetalle;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author Rodrigo Tovar Vidal
 * @author Leonardo Flores Leyva
 * @author Ramón Valencia Hernández
 * @author Isaac Eduardo Guerrero Ayón
 */
public interface DetalleRepository extends JpaRepository<Detalle, Integer> {    
    public List<Detalle> findByCategoria(CategoriaDetalle categoria);
}