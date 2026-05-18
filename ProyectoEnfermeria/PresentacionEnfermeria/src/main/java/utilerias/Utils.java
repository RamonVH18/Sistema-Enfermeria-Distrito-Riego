package utilerias;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 *
 * @author Rodrigo Tovar Vidal
 * @author Leonardo Flores Leyva
 * @author Ramón Valencia Hernández
 * @author Isaac Eduardo Guerrero Ayón
 */
public class Utils {

    public static String obtenerFechaTraducida(LocalDate fecha) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, d 'de' MMMM 'de' yyyy", new Locale("es", "ES"));
        String fechaString = fecha.format(formatter);

        return fechaString.substring(0, 1).toUpperCase() + fechaString.substring(1);
    }

    public static String formatoFecha(LocalDate fecha) {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return fecha.format(format);
    }

    public static String formatoHora(LocalTime hora) {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("HH:mm");
        return hora.format(format);
    }
}