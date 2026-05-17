package servicios;

import entidades.Empleado;
import entidades.Enfermero;
import repositorios.EnfermeroRepository;
import repositorios.UsuarioRepository;
import entidades.Usuario;
import exception.UsuarioException;
import interfaces.IServicioUsuarios;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import response.UsuarioResponse;

/**
 *
 * @author isaac
 * @author Leonardo Flores Leyva
 */
@Service
@Validated
public class ServicioUsuarios implements IServicioUsuarios {

    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private EnfermeroRepository enfermeroRepository;
    
    /**
     * Método para validar el inicio de sesión manual
     * @param email El correo ingresado
     * @param password La contraseña ingresada
     * @return El objeto Usuario si es válido, de lo contrario lanza una excepción
     */
    @Override
    public UsuarioResponse login(String email, String password) {
        
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new UsuarioException("Usuario no encontrado", HttpStatus.BAD_REQUEST, "400"));

        if (!usuario.getPassword().equals(password)) {
            throw new UsuarioException("Contraseña incorrecta", HttpStatus.BAD_REQUEST, "400");
        }

        Empleado empleado = usuario.getEmpleado();
        
        Enfermero enfermero = enfermeroRepository.findByEmpleadoIdEmpleado(empleado.getId()).orElse(null);

        if (enfermero == null) {
            // Ética profesional: Acceso denegado por falta de privilegios
            throw new UsuarioException("Acceso denegado: Solo el personal de enfermería puede iniciar sesión.", HttpStatus.BAD_REQUEST, "400");
        }

        // 4. Si todo es correcto, devolvemos el DTO
        String nombreCompleto = empleado.getNombres() + " " + empleado.getApellidoPaterno();
        return new UsuarioResponse(enfermero.getId(), nombreCompleto, usuario.getEmail());
    }
}