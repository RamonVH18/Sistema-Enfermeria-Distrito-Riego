package repositorios;

import entidades.Usuario;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author Rodrigo Tovar Vidal
 * @author Leonardo Flores Leyva
 * @author Ramón Valencia Hernández
 * @author Isaac Eduardo Guerrero Ayón
 */
public interface UsuarioRepository extends JpaRepository<Usuario, Integer>{    
    Optional<Usuario> findByEmail(String email);
}