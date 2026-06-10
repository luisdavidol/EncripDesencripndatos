package pe.com.claro.ente.motor.pagos.config.common.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.apache.commons.codec.binary.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import pe.com.claro.ente.motor.pagos.config.common.exception.DBException;
import pe.com.claro.ente.motor.pagos.config.common.exception.WSException;
import pe.com.claro.ente.motor.pagos.config.common.property.Constantes;
import pe.com.claro.ente.motor.pagos.config.common.property.PropertiesExternos;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.sql.Connection;
import java.text.SimpleDateFormat;

import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

@Component
public class ClaroUtil {
  
  private static final Logger LOG = LoggerFactory.getLogger(ClaroUtil.class);
  
  @Autowired
  private PropertiesExternos prop;
  
  public static String printPrettyJSONString(Object o) {
    String response = "";
    try {
      response = new ObjectMapper()
          .configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false)
          .writerWithDefaultPrettyPrinter()
          .writeValueAsString(o);
    } catch (Exception e) {
      LOG.error("Error al convertir a JSON: ", e);
    }
    return response;
  }
  
  public static void logRequest(Object request) {
    try {
      LOG.info("Request: {}", printPrettyJSONString(request));
    } catch (Exception e) {
      LOG.error("Error al loguear el request: ", e);
    }
  }
  
  public static void logResponse(Object response) {
    try {
      LOG.info("Response: {}", printPrettyJSONString(response));
    } catch (Exception e) {
      LOG.error("Error al loguear el response: ", e);
    }
  }
  
  public static void inicioActividad(String mensajeTransaccion, String actividad) {
    LOG.info("[{}] Inicio de actividad: {}", mensajeTransaccion, actividad);
  }
  
  public static void finActividad(String mensajeTransaccion, String actividad) {
    LOG.info("[{}] Fin de actividad: {}", mensajeTransaccion, actividad);
  }
  
  public static String dateAString(Date fecha, String formato) {
    if (fecha == null) {
      return "";
    }
    SimpleDateFormat formatoDF = new SimpleDateFormat(formato);
    return formatoDF.format(fecha);
  }
  
  public static String obtenerFechaActualConFormato(String formatoFecha) {
    Date fechaActual = new Date();
    SimpleDateFormat formato = new SimpleDateFormat(formatoFecha);
    formato.setTimeZone(TimeZone.getDefault());
    return formato.format(fechaActual);
  }
  
  public static void metodoFinal(String actividad) {
    LOG.info(Constantes.SEPARADOR_DOBLE);
    LOG.info(Constantes.FIN_METODO + actividad + Constantes.OUT_METODO);
    LOG.info(Constantes.SEPARADOR_DOBLE);
  }
  
  public static void metodoInicial(String actividad) {
    LOG.info(Constantes.SEPARADOR_DOBLE);
    LOG.info(Constantes.INICIO_METODO + actividad + Constantes.OUT_METODO);
    LOG.info(Constantes.SEPARADOR_DOBLE);
  }
  
  public void capturarError(Exception e, String nombreComponente, String nombreMetodo) throws WSException {
    
    String error = e + Constantes.TEXTO_VACIO;
    
    if (error.contains(Constantes.EXCEPTION_WS_TIMEOUT_01) || error.contains(Constantes.EXCEPTION_WS_TIMEOUT_02)) {
      throw new WSException(prop.codigoIdt1, String.format(prop.mensajeIdt1, nombreComponente, nombreMetodo), e);
      
    } else if (error.contains(Constantes.EXCEPTION_WS_NO_DISPONIBLE_01)
        || error.contains(Constantes.EXCEPTION_WS_NO_DISPONIBLE_02)
        || error.contains(Constantes.EXCEPTION_WS_NO_DISPONIBLE_03)
        || error.contains(Constantes.EXCEPTION_WS_NO_DISPONIBLE_04)) {
      throw new WSException(prop.codigoIdt2, String.format(prop.mensajeIdt2, nombreComponente, nombreMetodo), e);
      
    } else {
      throw new WSException(prop.codigoIdt3,
          String.format(prop.mensajeIdt3, error), e);
    }
  }
  
  public static String evaluaValidaciones(BindingResult bindingResult) {
    if (bindingResult.hasFieldErrors()) {
      StringBuilder errorMessage = new StringBuilder();
      for (FieldError error : bindingResult.getFieldErrors()) {
        errorMessage.append(error.getField() + "-" + error.getDefaultMessage());
        errorMessage.append(" ");
      }
      return errorMessage.toString();
    }
    
    return Constantes.STRING_VACIO;
  }
  
  public static String encodeBase64(String value) {
    if (value == null || value.isEmpty()) {
      return "";
    }
    return java.util.Base64.getEncoder().encodeToString(value.getBytes());
  }
  
  public static String getAuthorization(String usuario, String clave) {
    if (usuario == null || clave == null) {
      return "";
    }
    String credentials = usuario + ":" + clave;
    return "Basic " + encodeBase64(credentials);
  }
  
  public static void logInfoServicio(String menTran, String componente, String metodo, String url, int conTimeout, int excTimeout) {
    String prefix = "[" + componente + Constantes.PUNTO + metodo + "] ";
    String mensaje = menTran + prefix;
    LOG.info(Constantes.LOG3, mensaje, Constantes.NOMBRE_SERVICIO, componente);
    LOG.info(Constantes.LOG3, mensaje, Constantes.METODO_SERVICIO, metodo);
    LOG.info(Constantes.LOG3, mensaje, Constantes.URL_SERVICIO, url);
    LOG.info(Constantes.LOG3, mensaje, Constantes.CONEX_TIMEOUT, conTimeout);
    LOG.info(Constantes.LOG3, mensaje, Constantes.EJEC_TIMEOUT, excTimeout);
  }
  
  public static void capturarErrorDB(Exception e, String storedProcedure, String nombreDB, String idt1Codigo,
                                     String idt2Codigo, String idt1Mensaje, String idt2Mensaje) throws DBException {
    
    LOG.error(Constantes.EXCEPTIONTEXT + nombreDB, e);
    if (ClaroUtil.getErrorTrace(e).toUpperCase(Locale.getDefault()).contains(Constantes.SQLTIMEOUTEXCEPTION)) {
      LOG.info(Constantes.TEXTOERRORTIMEOUT + String.format(idt1Mensaje, storedProcedure, nombreDB), e);
      throw new DBException(idt1Codigo, String.format(idt1Mensaje, storedProcedure, nombreDB), e.getMessage(), e,
          Constantes.UNO, storedProcedure);
    } else {
      LOG.info(Constantes.TEXTOERRORDISPONIBILIDAD + String.format(idt2Mensaje, storedProcedure, nombreDB), e);
      throw new DBException(idt2Codigo, String.format(idt2Mensaje, storedProcedure, nombreDB), e.getMessage(), e,
          Constantes.UNO, storedProcedure);
    }
  }
  
  public static void cerrarConexiones(Connection conn, StringBuilder storedProcedure, String msj) {
    try {
      if (conn != null) {
        conn.close();
        LOG.info(msj + Constantes.CONEXION_CERRADA_EXITOSAMENTE_CONN);
      }
    } catch (Exception e) {
      LOG.error(msj + Constantes.ERROR_CERRAR_RECURSOS_SP + storedProcedure + Constantes.PARA_MAYOR_DETALLE_ORIGINAL,
          e);
    }
  }
  
  public static String getErrorTrace(Exception error) {
    StringWriter errors = new StringWriter();
    error.printStackTrace(new PrintWriter(errors));
    return String.valueOf(errors.toString());
  }
  
  public static String desencriptar(String textoEncriptado, String llave)  {
    byte[] result = Base64.decodeBase64(llave.getBytes(StandardCharsets.UTF_8));
    String secretKey = new String(result, StandardCharsets.UTF_8);
    String base64EncryptedString = "";
    try {
      byte[] message = Base64.decodeBase64(textoEncriptado.getBytes("utf-8"));
      MessageDigest md = MessageDigest.getInstance("MD5");
      byte[] digestOfPassword = md.digest(secretKey.getBytes("utf-8"));
      byte[] keyBytes = Arrays.copyOf(digestOfPassword, 24);
      SecretKey key = new SecretKeySpec(keyBytes, "DESede");
      Cipher decipher = Cipher.getInstance("DESede");
      decipher.init(2, key);
      byte[] plainText = decipher.doFinal(message);
      base64EncryptedString = new String(plainText, "UTF-8");
    } catch (Exception exception) {
      LOG.error("Error al desencriptar: ", exception);
    }
    return base64EncryptedString;
  }

  public static String encriptar(String textoPlano, String llave) {
    byte[] result = Base64.decodeBase64(llave.getBytes(StandardCharsets.UTF_8));
    String secretKey = new String(result, StandardCharsets.UTF_8);
    String base64EncryptedString = "";
    try {
      byte[] message = textoPlano.getBytes("UTF-8");
      MessageDigest md = MessageDigest.getInstance("MD5");
      byte[] digestOfPassword = md.digest(secretKey.getBytes("utf-8"));
      byte[] keyBytes = Arrays.copyOf(digestOfPassword, 24);
      SecretKey key = new SecretKeySpec(keyBytes, "DESede");
      Cipher cipher = Cipher.getInstance("DESede");
      cipher.init(1, key);
      byte[] encryptedBytes = cipher.doFinal(message);
      base64EncryptedString = Base64.encodeBase64String(encryptedBytes);
    } catch (Exception exception) {
      LOG.error("Error al encriptar: ", exception);
    }
    return base64EncryptedString;
  }
  
  public static String validarHeaders(String idTransaccion, String msgid, String timestamp, String userId, String accept, String canal) {
    StringBuilder errorMessage = new StringBuilder();
    
    String[][] headers = {
        {"idTransaccion", idTransaccion},
        {"msgid", msgid},
        {"timestamp", timestamp},
        {"userId", userId},
        {"accept", accept},
        {"canal", canal}
    };
    
    for (String[] header : headers) {
      String fieldName = header[0];
      String fieldValue = header[1];
      
      if (fieldValue == null || fieldValue.trim().isEmpty()) {
        errorMessage.append(fieldName).append("-El campo es requerido ");
      }
    }
    
    return errorMessage.toString().trim();
  }
  
}
