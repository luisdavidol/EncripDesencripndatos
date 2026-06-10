package pe.com.claro.ente.motor.pagos.config.domain.service;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.com.claro.ente.motor.pagos.config.canonical.header.HeaderRequest;
import pe.com.claro.ente.motor.pagos.config.canonical.request.ConsultarConfiguracionRequest;
import pe.com.claro.ente.motor.pagos.config.canonical.request.ValidaPasarelaRequest;
import pe.com.claro.ente.motor.pagos.config.canonical.response.ConsultarConfiguracionResponse;
import pe.com.claro.ente.motor.pagos.config.canonical.response.ValidaPasarelaResponse;
import pe.com.claro.ente.motor.pagos.config.canonical.type.ConsultarConfiguracionResponseDataType;
import pe.com.claro.ente.motor.pagos.config.canonical.type.ResponseValidaPasarelaDataType;
import pe.com.claro.ente.motor.pagos.config.common.exception.DBException;
import pe.com.claro.ente.motor.pagos.config.common.exception.DesencriptacionException;
import pe.com.claro.ente.motor.pagos.config.repository.MotorPagosDao;
import pe.com.claro.ente.motor.pagos.config.repository.bean.ConsultarCredencialPasarelaInput;
import pe.com.claro.ente.motor.pagos.config.repository.bean.CredPasarelaBean;
import pe.com.claro.ente.motor.pagos.config.canonical.type.ResponseAuditType;
import pe.com.claro.ente.motor.pagos.config.common.property.Constantes;
import pe.com.claro.ente.motor.pagos.config.common.property.PropertiesExternos;
import pe.com.claro.ente.motor.pagos.config.common.util.ClaroUtil;
import pe.com.claro.ente.motor.pagos.config.repository.bean.PasarelaPorCanalResponse;

@Service
public class MotorPagosConfiguracionService {

	private static final Logger logger = LoggerFactory.getLogger(MotorPagosConfiguracionService.class);

	@Autowired
	private PropertiesExternos propertiesExternos;

	@Autowired
	private MotorPagosDao motorPagosDao;

	public ConsultarConfiguracionResponse consultarConfiguracion(HeaderRequest headerRequest,
			ConsultarConfiguracionRequest request) {
		String idTransaccion = headerRequest.getIdTransaccion();
		String msjTx = "[" + idTransaccion + "] ";

		ConsultarConfiguracionResponse response = new ConsultarConfiguracionResponse();
		ResponseAuditType responseAuditType = new ResponseAuditType();
		responseAuditType.setIdTransaccion(idTransaccion);

		try {

			ClaroUtil.inicioActividad(msjTx, Constantes.ACT_2_CONSULTAR_CONFIGURACION);

			CredPasarelaBean credencialesPasarela = consultarCredenciales(msjTx, request);

			ClaroUtil.finActividad(msjTx, Constantes.ACT_2_CONSULTAR_CONFIGURACION);

			if (StringUtils.isNotBlank(credencialesPasarela.getMensajeError())) {
				responseAuditType.setCodigoRespuesta(propertiesExternos.codigoIdf2ConsultarConfiguracion);
				responseAuditType.setMensajeRespuesta(propertiesExternos.mensajeIdf2ConsultarConfiguracion);
				response.setResponseAudit(responseAuditType);
				return response;
			}

			response.setResponseData(new ConsultarConfiguracionResponseDataType());
			response.getResponseData().setCodigoComercio(
					desencripta2Veces(credencialesPasarela.getCredenciales().get(0).getCredvComercio()));
			response.getResponseData().setUsuarioPasarela(
					desencripta2Veces(credencialesPasarela.getCredenciales().get(0).getCredvUsuario()));
			response.getResponseData().setContraPasarela(
					desencripta2Veces(credencialesPasarela.getCredenciales().get(0).getCredvPassword()));
			response.getResponseData().setLlavePublica(
					desencripta2Veces(credencialesPasarela.getCredenciales().get(0).getLlavePublica()));
			responseAuditType.setCodigoRespuesta(propertiesExternos.codigoIdf0ConsultarConfiguracion);
			responseAuditType.setMensajeRespuesta(propertiesExternos.mensajeIdf0ConsultarConfiguracion);
			response.setResponseAudit(responseAuditType);

		} catch (DBException dbEx) {
			logger.error(msjTx + Constantes.EXCEPCION_REST + Constantes.GUION + Constantes.EX_CODIGO_RESPUESTA
					+ dbEx.getCode(), dbEx);
			responseAuditType.setCodigoRespuesta(dbEx.getCode());
			responseAuditType.setMensajeRespuesta(dbEx.getMessage());
			response.setResponseAudit(responseAuditType);
		} catch (Exception e) {
			logger.error(msjTx + Constantes.ERROR_EXCEPTION + Constantes.GUION + Constantes.EX_MENSAJE_RESPUESTA
					+ e.getMessage(), e);
			responseAuditType.setCodigoRespuesta(propertiesExternos.codigoIdt3);
			responseAuditType.setMensajeRespuesta(String.format(propertiesExternos.mensajeIdt3, e.getMessage()));
			response.setResponseAudit(responseAuditType);
		}

		return response;
	}

	public ValidaPasarelaResponse validaPasarela(HeaderRequest headerRequest, ValidaPasarelaRequest request) {
		String idTransaccion = headerRequest.getIdTransaccion();
		String msjTx = "[" + idTransaccion + "] ";

		ValidaPasarelaResponse response = new ValidaPasarelaResponse();
		ResponseAuditType responseAudit = new ResponseAuditType();
		responseAudit.setIdTransaccion(idTransaccion);

		try {

			ClaroUtil.inicioActividad(msjTx, Constantes.ACT_2_CONSULTAR_PASARELA_PAGO);

			PasarelaPorCanalResponse pasarelaPorCanalResponse = validarPasarelaPorCanal(msjTx, request);

			if (StringUtils.isNotBlank(pasarelaPorCanalResponse.getMensajeError())) {
				responseAudit.setCodigoRespuesta(propertiesExternos.codigoIdf2ValidaPasarela);
				responseAudit.setMensajeRespuesta(propertiesExternos.mensajeIdf2ValidaPasarela);
				response.setResponseAudit(responseAudit);
				return response;
			}

			response.setResponseData(new ResponseValidaPasarelaDataType());
			response.getResponseData().setCodigoPasarela(String.valueOf(pasarelaPorCanalResponse.getPasarela()));

			responseAudit.setCodigoRespuesta(propertiesExternos.codigoIdf0ValidaPasarela);
			responseAudit.setMensajeRespuesta(propertiesExternos.mensajeIdf0ValidaPasarela);
			response.setResponseAudit(responseAudit);

		} catch (DBException dbEx) {
			logger.error(msjTx + Constantes.EXCEPCION_REST + Constantes.GUION + Constantes.EX_CODIGO_RESPUESTA
					+ dbEx.getCode(), dbEx);
			responseAudit.setCodigoRespuesta(dbEx.getCode());
			responseAudit.setMensajeRespuesta(dbEx.getMessage());
			response.setResponseAudit(responseAudit);
		} catch (Exception e) {
			logger.error(msjTx + Constantes.ERROR_EXCEPTION + Constantes.GUION + Constantes.EX_MENSAJE_RESPUESTA
					+ e.getMessage(), e);
			responseAudit.setCodigoRespuesta(propertiesExternos.codigoIdt3);
			responseAudit.setMensajeRespuesta(String.format(propertiesExternos.mensajeIdt3, e.getMessage()));
			response.setResponseAudit(responseAudit);
		}

		return response;
	}

	private CredPasarelaBean consultarCredenciales(String msjTx,
			ConsultarConfiguracionRequest consultarConfiguracionRequest) throws DBException {

		ConsultarCredencialPasarelaInput input = new ConsultarCredencialPasarelaInput();
		input.setCodPasarela(Long.valueOf(consultarConfiguracionRequest.getCodigoPasarela()));
		input.setFlag(consultarConfiguracionRequest.getFlag());
		input.setMedPago(Long.valueOf(consultarConfiguracionRequest.getMedioPago()));
		input.setCodPortal(Long.valueOf(consultarConfiguracionRequest.getCodigoPortal()));
		return motorPagosDao.consultarCredencialPasarela(msjTx, input);
	}

	private String desencripta2Veces(String texto) throws DesencriptacionException {
		try {
			String valorDesencriptado1 = ClaroUtil.desencriptar(texto,
					propertiesExternos.llaveDesecriptacionCredenciales);
			return ClaroUtil.desencriptar(valorDesencriptado1, propertiesExternos.llaveDesecriptacionCredenciales);
		} catch (Exception e) {
			throw new DesencriptacionException("Error al desencriptar el texto dos veces", e);
		}
	}

	private String encripta2Veces(String texto) throws DesencriptacionException {
		try {
			String valorEncriptado1 = ClaroUtil.encriptar(texto,
					propertiesExternos.llaveDesecriptacionCredenciales);
			return ClaroUtil.encriptar(valorEncriptado1, propertiesExternos.llaveDesecriptacionCredenciales);
		} catch (Exception e) {
			throw new DesencriptacionException("Error al encriptar el texto dos veces", e);
		}
	}

	private PasarelaPorCanalResponse validarPasarelaPorCanal(String msjTx, ValidaPasarelaRequest request)
			throws DBException {
		return motorPagosDao.consultarPasarelaPorCanal(msjTx, request.getCodigoPortal());
	}
}
