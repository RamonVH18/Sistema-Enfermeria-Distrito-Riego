package servicios;

import dtos.EmpleadoSinExpedienteDTO;
import repositorios.DetalleExtraRepository;
import repositorios.ExpedienteMedicoRepository;
import repositorios.RegistroMedicoRepository;
import dtos.ReporteRegistroDTO;
import entidades.Detalle;
import entidades.DetalleExtra;
import entidades.Empleado;
import entidades.ExpedienteMedico;
import entidades.RegistroMedico;
import enums.AtributoFisico;
import enums.CategoriaDetalle;
import enums.TipoSangre;
import excepciones.ExpedientesException;
import interfaces.IServicioExpedientes;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mapper.DetalleExtraMapper;
import mapper.ExpedienteMedicoMapper;
import mapper.RegistroMedicoMapper;
import mapper.ReporteRegistroMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import repositorios.DetalleRepository;
import repositorios.EmpleadoRepository;
import request.AgregarExpedienteRequest;
import request.AntecedentesRequest;
import request.AtributosFisicosRequest;
import response.AgregarExpedienteResponse;
import response.DatosEmpleadoResponse;
import response.AntecedenteResponse;
import response.AtributoFisicoResponse;
import response.ExpedienteConfigResponse;
import response.SignosVitalesResponse;

/**
 *
 * @author Rodrigo Tovar Vidal
 * @author Leonardo Flores Leyva
 * @author Ramón Valencia Hernández
 * @author Isaac Eduardo Guerrero Ayón
 */
@Service
public class ServicioExpedientes implements IServicioExpedientes {

    private final EmpleadoRepository empleadoRepository;
    private final ExpedienteMedicoRepository expedientesRepository;
    private final RegistroMedicoRepository registroMedicoRepository;
    private final DetalleExtraRepository detalleExtraRepository;
    private final DetalleRepository detalleRepository;

    private final DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("dd-MM-yyyy : HH:mm:ss");

    public ServicioExpedientes(
            EmpleadoRepository empleadoRepository,
            ExpedienteMedicoRepository expedientesRepository,
            RegistroMedicoRepository registroMedicoRepository,
            DetalleExtraRepository detalleExtraRepository,
            DetalleRepository detalleRepository
    ) {
        this.empleadoRepository = empleadoRepository;
        this.expedientesRepository = expedientesRepository;
        this.registroMedicoRepository = registroMedicoRepository;
        this.detalleExtraRepository = detalleExtraRepository;
        this.detalleRepository = detalleRepository;
    }

    @Override
    public AgregarExpedienteResponse agregarExpedienteEmpleado(AgregarExpedienteRequest exp) {
        // 1. Validaciones de Negocio Primarias
        if (expedientesRepository.existsByNumeroSeguridadSocial(exp.getNss())) {
            throw new ExpedientesException("El NSS '" + exp.getNss() + "' ya está asignado a otro expediente.", HttpStatus.CONFLICT, "409");
        }

        // También sería bueno verificar si el empleado ya tiene un expediente activo
        if (expedientesRepository.existsByEmpleadoId(exp.getIdEmpleado())) {
            throw new ExpedientesException(
                    "El empleado con ID " + exp.getIdEmpleado() + " ya cuenta con un expediente médico.",
                    HttpStatus.CONFLICT,
                    "409"
            );
        }

        Empleado empleado = empleadoRepository.getReferenceById(exp.getIdEmpleado());
        ExpedienteMedico expediente = new ExpedienteMedico(
                TipoSangre.desdeString(exp.getTipoSangre()),
                exp.getNss(),
                empleado
        );

        List<AntecedentesRequest> antecedentes = exp.getAntecedentes();
        if (antecedentes != null) {
            for (AntecedentesRequest a : antecedentes) {
                Detalle detalle = detalleRepository.getReferenceById(a.getIdDetalle());

                expediente.getDetallesExtra().add(
                        new DetalleExtra(a.getDetalle(), detalle, expediente));
            }
        }

        Map<String, AtributosFisicosRequest> atributos = exp.getAtributos();
        if (atributos != null) {
            for (AtributoFisico a : AtributoFisico.values()) {
                AtributosFisicosRequest atributo = atributos.get(a.name());
                if (atributo == null) {
                    continue;
                }
                Detalle detalle = detalleRepository.getReferenceById(atributo.getIdDetalle());
                String valor = AtributosFisicosMapper.convertirPropiedadesAXML(atributo.getPropiedades(), a);
                expediente.getDetallesExtra().add(
                        new DetalleExtra(valor, detalle, expediente)
                );
            }
        }
        expediente = expedientesRepository.save(expediente);
        return new AgregarExpedienteResponse(expediente.getId());
    }

    @Override
    public List<DatosEmpleadoResponse> obtenerDatosPrincipalesEmpleados() {
        List<ExpedienteMedico> expedientes = expedientesRepository.findAll();
        if (expedientes.isEmpty()) {
            throw new ExpedientesException("No existen registros.", HttpStatus.BAD_REQUEST, "400");
        }
        return ExpedienteMedicoMapper.toDatosEmpleadoResponse(expedientes);
    }

    @Override
    public SignosVitalesResponse obtenerSignosVitalesEmpleado(Integer idExpediente) {
        ExpedienteMedico expediente = expedientesRepository.findById(idExpediente).get();
        RegistroMedico registro = registroMedicoRepository.findFirstByExpedienteMedicoOrderByFechaCreacion(expediente);
        if (registro == null) {
            throw new ExpedientesException("No se encontro el registro medico.", HttpStatus.BAD_REQUEST, "400");
        }
        return RegistroMedicoMapper.toSignosVitalesResponse(registro);
    }

    @Override
    public Map<String, List<AntecedenteResponse>> obtenerAntecedentesEmpleado(Integer idEmpleado) {
        
        ExpedienteMedico ex = expedientesRepository.findByEmpleadoId(idEmpleado);
        List<DetalleExtra> detalles = detalleExtraRepository.findByExpedienteYCategoria(ex.getId(), CategoriaDetalle.ANTECEDENTE);
        if (detalles.isEmpty()) {
            throw new ExpedientesException("No se encontraron detalles medicos.", HttpStatus.BAD_REQUEST, "400");
        }
        return DetalleExtraMapper.toDetalleResponseMap(detalles);
    }

    @Override
    public Map<String, AtributoFisicoResponse> obtenerAtributosFisicosEmpleados(Integer idEmpleado) {
        ExpedienteMedico ex = expedientesRepository.findByEmpleadoId(idEmpleado);
        List<DetalleExtra> detalles = detalleExtraRepository.findByExpedienteYCategoria(ex.getId(), CategoriaDetalle.ATRIBUTO_FISICO);
        if (detalles.isEmpty()) {
            throw new ExpedientesException("No se encontraron detalles medicos.", HttpStatus.BAD_REQUEST, "400");
        }
        return AtributosFisicosMapper.toDetalleExtraResponse(detalles);
    }

    @Override
    public ExpedienteConfigResponse obtenerInfoConfiguracionExpediente() {

        List<Detalle> antecedentes = detalleRepository.findByCategoria(CategoriaDetalle.ANTECEDENTE);
        //Mapa de antecedentes
        Map<String, Integer> ant = new HashMap<>();

        for (Detalle d : antecedentes) {
            ant.put(d.getNombreDetalle(), d.getId());
        }
        List<Detalle> atributos = detalleRepository.findByCategoria(CategoriaDetalle.ATRIBUTO_FISICO);
        //Mapa de atributos
        Map<String, Integer> atr = new HashMap<>();
        for (Detalle d : atributos) {
            atr.put(d.getNombreDetalle(), d.getId());
        }

        List<String> tiposSangre = new ArrayList<>();
        for (TipoSangre t : TipoSangre.values()) {
            tiposSangre.add(t.getValor());
        }

        List<EmpleadoSinExpedienteDTO> empleadosSinExpediente = new ArrayList<>();
        for (Empleado e : empleadoRepository.findEmpleadosSinExpediente()) {
            empleadosSinExpediente.add(new EmpleadoSinExpedienteDTO(e.getId(), e.getNombreCompleto()));
        }

        return new ExpedienteConfigResponse(empleadosSinExpediente, ant, atr, tiposSangre);
    }

    @Override
    public List<ReporteRegistroDTO> obtenerUltimoRegistroPacientes() {

        List<ReporteRegistroDTO> registrosMedicosDTO = new ArrayList<>();

        List<RegistroMedico> registrosMedicos = registroMedicoRepository.findAllLastRecordEach();
        // Cada registro se mapea a su dto y se agrega a la lista
        registrosMedicos.stream().forEach(r -> {
            registrosMedicosDTO.add(ReporteRegistroMapper.toDTO(r));
        });

        return registrosMedicosDTO;
    }
}
