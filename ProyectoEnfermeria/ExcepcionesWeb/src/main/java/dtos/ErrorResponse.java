package dtos;

import java.time.LocalDateTime;
import java.util.Map;

/**
 *
 * @author Rodrigo Tovar Vidal
 * @author Leonardo Flores Leyva
 * @author Ramón Valencia Hernández
 * @author Isaac Eduardo Guerrero Ayón
 */
public record ErrorResponse(
    String codigo,
    String mensaje,
    int estado,
    LocalDateTime fecha,
    Map<String, String> detalles // Ideal para errores de validación de campos
) {}