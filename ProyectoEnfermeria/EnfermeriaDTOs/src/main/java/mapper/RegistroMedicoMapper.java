package mapper;

import entidades.RegistroMedico;
import response.SignosVitalesResponse;

/**
 *
 * @author Rodrigo Tovar Vidal
 * @author Leonardo Flores Leyva
 * @author Ramón Valencia Hernández
 * @author Isaac Eduardo Guerrero Ayón
 */
public class RegistroMedicoMapper {

    public static SignosVitalesResponse toSignosVitalesResponse(RegistroMedico r) {
        Float imc = (float) (r.getPeso() / Math.pow(r.getAltura(), 2));
        return new SignosVitalesResponse(
                r.getAltura(),
                r.getPeso(),
                r.getPresionSistolica(),
                r.getPresionDiatolica(),
                r.getGlucosa(),
                r.getOxigenacion(),
                imc,
                r.getFrecuenciaCardiaca(),
                r.getTemperatura()
        );
    }
}