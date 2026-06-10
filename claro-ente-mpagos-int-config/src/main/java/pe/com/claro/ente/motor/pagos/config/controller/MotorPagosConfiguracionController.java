package pe.com.claro.ente.motor.pagos.config.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.com.claro.ente.motor.pagos.config.canonical.header.HeaderRequest;
import pe.com.claro.ente.motor.pagos.config.canonical.request.ConsultarConfiguracionRequest;
import pe.com.claro.ente.motor.pagos.config.canonical.request.ValidaPasarelaRequest;
import pe.com.claro.ente.motor.pagos.config.canonical.response.ConsultarConfiguracionResponse;
import pe.com.claro.ente.motor.pagos.config.canonical.response.ValidaPasarelaResponse;
import pe.com.claro.ente.motor.pagos.config.canonical.type.ResponseAuditType;
import pe.com.claro.ente.motor.pagos.config.common.property.Constantes;
import pe.com.claro.ente.motor.pagos.config.common.property.PropertiesExternos;
import pe.com.claro.ente.motor.pagos.config.common.util.ClaroUtil;
import pe.com.claro.ente.motor.pagos.config.domain.service.MotorPagosConfiguracionService;

import javax.validation.Valid;
import java.text.MessageFormat;

@RestController
@RequestMapping(Constantes.BASEPATH_CONTROLLER)
public class MotorPagosConfiguracionController {
  
  private static final Logger logger = LoggerFactory.getLogger(MotorPagosConfiguracionController.class);
  
  @Autowired
  private PropertiesExternos propertiesExternos;
  
  @Autowired
  private MotorPagosConfiguracionService motorPagosConfiguracionService;
  
  @PostMapping(value = Constantes.VALIDA_PASARELA, consumes = "application/json", produces = "application/json")
  public ValidaPasarelaResponse validaPasarela(@RequestHeader(name = "idTransaccion") String idTransaccion,
                                               @RequestHeader(name = "msgid") String msgid,
                                               @RequestHeader(name = "timestamp") String timestamp,
                                               @RequestHeader(name = "userId") String userId,
                                               @RequestHeader(name = "accept") String accept,
                                               @RequestHeader(name = "canal") String canal,
                                               @Valid @RequestBody ValidaPasarelaRequest request, BindingResult bindingResult) {
    
    HeaderRequest headerRequest = completarHeaderRequest(idTransaccion, msgid, timestamp, userId, accept, canal);
    long tiempoInicio = System.currentTimeMillis();
    
    ValidaPasarelaResponse response = new ValidaPasarelaResponse();
    ResponseAuditType responseAuditType = new ResponseAuditType();
    responseAuditType.setIdTransaccion(idTransaccion);
    String msjTrx = Constantes.IDTX + idTransaccion + Constantes.CHAR_CORCHETE_DERECHO;
    ClaroUtil.metodoInicial(Constantes.VALIDA_PASARELA);
    
    try {
      logger.info(Constantes.LOG_HEADER + ClaroUtil.printPrettyJSONString(headerRequest));
      logger.info(Constantes.LOG_REQUEST + ClaroUtil.printPrettyJSONString(request));
      ClaroUtil.inicioActividad(msjTrx, Constantes.ACT_1_VALIDAR_PARAMETROS);
      
      // Validación de headers
      String validacionHeaders = ClaroUtil.validarHeaders(idTransaccion, msgid, timestamp, userId, accept, canal);
      if (!validacionHeaders.isEmpty()) {
        responseAuditType.setCodigoRespuesta(propertiesExternos.codigoIdf1ValidaPasarela);
        responseAuditType.setMensajeRespuesta(propertiesExternos.mensajeIdf1ValidaPasarela.concat(validacionHeaders));
        response.setResponseAudit(responseAuditType);
        logger.info(Constantes.SEPARADOR_DOS_LLAVES, Constantes.RESPONSE_BODY, ClaroUtil.printPrettyJSONString(response));
        logger.info(MessageFormat.format(Constantes.TIPO_TOTAL_PROCESO, msjTrx, (System.currentTimeMillis() - tiempoInicio)));
        ClaroUtil.metodoFinal(Constantes.VALIDA_PASARELA);
        return response;
      }
      
      String validacionParametros = ClaroUtil.evaluaValidaciones(bindingResult);
      
      if (!validacionParametros.isEmpty()) {
        responseAuditType.setCodigoRespuesta(propertiesExternos.codigoIdf1ValidaPasarela);
        responseAuditType.setMensajeRespuesta(propertiesExternos.mensajeIdf1ValidaPasarela.concat(validacionParametros));
        response.setResponseAudit(responseAuditType);
        logger.info(Constantes.SEPARADOR_DOS_LLAVES, Constantes.RESPONSE_BODY, ClaroUtil.printPrettyJSONString(response));
        logger.info(MessageFormat.format(Constantes.TIPO_TOTAL_PROCESO, msjTrx, (System.currentTimeMillis() - tiempoInicio)));
        ClaroUtil.metodoFinal(Constantes.VALIDA_PASARELA);
        return response;
      }
      ClaroUtil.finActividad(msjTrx, Constantes.ACT_1_VALIDAR_PARAMETROS);
      response = motorPagosConfiguracionService.validaPasarela(headerRequest, request);
    } catch (Exception e) {
      logger.error(Constantes.ERROR_EXCEPTION, e);
      String error = e.getMessage() == null ? Constantes.ERROR_MENSAJE : e.getMessage();
      responseAuditType.setCodigoRespuesta(propertiesExternos.codigoIdt3);
      responseAuditType.setMensajeRespuesta(String.format(propertiesExternos.mensajeIdt3, error));
      response.setResponseAudit(responseAuditType);
      
    } finally {
      
      logger.info(Constantes.SEPARADOR_DOS_LLAVES, Constantes.RESPONSE_BODY, ClaroUtil.printPrettyJSONString(response));
      logger.info(MessageFormat.format(Constantes.TIPO_TOTAL_PROCESO, msjTrx, (System.currentTimeMillis() - tiempoInicio)));
      ClaroUtil.metodoFinal(Constantes.VALIDA_PASARELA);
    }
    
    return response;
  }
  
  @PostMapping(value = Constantes.CONSULTAR_CONFIGURACION, consumes = "application/json", produces = "application/json")
  public ConsultarConfiguracionResponse consultarConfiguracion(@RequestHeader(name = "idTransaccion") String idTransaccion,
                                                               @RequestHeader(name = "msgid") String msgid,
                                                               @RequestHeader(name = "timestamp") String timestamp,
                                                               @RequestHeader(name = "userId") String userId,
                                                               @RequestHeader(name = "accept") String accept,
                                                               @RequestHeader(name = "canal") String canal,
                                                               @Valid @RequestBody ConsultarConfiguracionRequest request, BindingResult bindingResult) {
    
    HeaderRequest headerRequest = completarHeaderRequest(idTransaccion, msgid, timestamp, userId, accept, canal);
    long tiempoInicio = System.currentTimeMillis();
    
    ConsultarConfiguracionResponse response = new ConsultarConfiguracionResponse();
    ResponseAuditType responseAuditType = new ResponseAuditType();
    responseAuditType.setIdTransaccion(idTransaccion);
    String msjTrx = Constantes.IDTX + idTransaccion + Constantes.CHAR_CORCHETE_DERECHO;
    ClaroUtil.metodoInicial(Constantes.CONSULTAR_CONFIGURACION);
    
    try {
      logger.info(Constantes.LOG_HEADER + ClaroUtil.printPrettyJSONString(headerRequest));
      logger.info(Constantes.LOG_REQUEST + ClaroUtil.printPrettyJSONString(request));
      ClaroUtil.inicioActividad(msjTrx, Constantes.ACT_1_VALIDAR_PARAMETROS);
      
      // Validación de headers
      String validacionHeaders = ClaroUtil.validarHeaders(idTransaccion, msgid, timestamp, userId, accept, canal);
      if (!validacionHeaders.isEmpty()) {
        responseAuditType.setCodigoRespuesta(propertiesExternos.codigoIdf1ConsultarConfiguracion);
        responseAuditType.setMensajeRespuesta(propertiesExternos.mensajeIdf1ConsultarConfiguracion.concat(validacionHeaders));
        response.setResponseAudit(responseAuditType);
        logger.info(Constantes.SEPARADOR_DOS_LLAVES, Constantes.RESPONSE_BODY, ClaroUtil.printPrettyJSONString(response));
        logger.info(MessageFormat.format(Constantes.TIPO_TOTAL_PROCESO, msjTrx, (System.currentTimeMillis() - tiempoInicio)));
        ClaroUtil.metodoFinal(Constantes.CONSULTAR_CONFIGURACION);
        return response;
      }
      
      String validacionParametros = ClaroUtil.evaluaValidaciones(bindingResult);
      
      if (!validacionParametros.isEmpty()) {
        responseAuditType.setCodigoRespuesta(propertiesExternos.codigoIdf1ConsultarConfiguracion);
        responseAuditType.setMensajeRespuesta(propertiesExternos.mensajeIdf1ConsultarConfiguracion.concat(validacionParametros));
        response.setResponseAudit(responseAuditType);
        logger.info(Constantes.SEPARADOR_DOS_LLAVES, Constantes.RESPONSE_BODY, ClaroUtil.printPrettyJSONString(response));
        logger.info(MessageFormat.format(Constantes.TIPO_TOTAL_PROCESO, msjTrx, (System.currentTimeMillis() - tiempoInicio)));
        ClaroUtil.metodoFinal(Constantes.CONSULTAR_CONFIGURACION);
        return response;
      }
      ClaroUtil.finActividad(msjTrx, Constantes.ACT_1_VALIDAR_PARAMETROS);
      response = motorPagosConfiguracionService.consultarConfiguracion(headerRequest, request);
    } catch (Exception e) {
      logger.error(Constantes.ERROR_EXCEPTION, e);
      String error = e.getMessage() == null ? Constantes.ERROR_MENSAJE : e.getMessage();
      responseAuditType.setCodigoRespuesta(propertiesExternos.codigoIdt3);
      responseAuditType.setMensajeRespuesta(String.format(propertiesExternos.mensajeIdt3, error));
      response.setResponseAudit(responseAuditType);
      
    } finally {
      
      logger.info(Constantes.SEPARADOR_DOS_LLAVES, Constantes.RESPONSE_BODY, ClaroUtil.printPrettyJSONString(response));
      logger.info(MessageFormat.format(Constantes.TIPO_TOTAL_PROCESO, msjTrx, (System.currentTimeMillis() - tiempoInicio)));
      ClaroUtil.metodoFinal(Constantes.CONSULTAR_CONFIGURACION);
    }
    
    return response;
  }
  
  
  private HeaderRequest completarHeaderRequest(String idTransaccion, String msgid, String timestamp, String userId, String accept, String canal) {
    HeaderRequest headerRequest = new HeaderRequest();
    try {
      headerRequest.setIdTransaccion(idTransaccion);
      headerRequest.setMsgid(msgid);
      headerRequest.setTimestamp(timestamp);
      headerRequest.setUserId(userId);
      headerRequest.setAccept(accept);
      headerRequest.setCanal(canal);
    } catch (Exception e) {
      logger.error(Constantes.ERROR + Constantes.GUION + Constantes.ERROR_EXCEPTION + e.getMessage(), e);
    }
    return headerRequest;
  }
  
}
