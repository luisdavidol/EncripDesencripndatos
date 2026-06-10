package pe.com.claro.ente.motor.pagos.config.repository;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import oracle.jdbc.OracleTypes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import pe.com.claro.ente.motor.pagos.config.common.exception.DBException;
import pe.com.claro.ente.motor.pagos.config.common.property.Constantes;
import pe.com.claro.ente.motor.pagos.config.common.property.PropertiesExternos;
import pe.com.claro.ente.motor.pagos.config.common.util.ClaroUtil;
import pe.com.claro.ente.motor.pagos.config.repository.bean.ConsultarCredencialPasarelaInput;
import pe.com.claro.ente.motor.pagos.config.repository.bean.CredPasarelaBean;
import pe.com.claro.ente.motor.pagos.config.repository.bean.CredPasarelaCursorBean;
import pe.com.claro.ente.motor.pagos.config.repository.bean.PasarelaPorCanalResponse;


@Repository
public class MotorPagosDaoImpl implements MotorPagosDao {
  
  private static final Logger logger = LoggerFactory.getLogger(MotorPagosDaoImpl.class);
  
  @Autowired
  private PropertiesExternos prop;
  
  @Autowired
  @Qualifier("motorPagosJndiName")
  private DataSource motorPagosJndiName;
  
  @Override
  public CredPasarelaBean consultarCredencialPasarela(String msgTx, ConsultarCredencialPasarelaInput input) throws DBException {
    String metodo = "consultarCredencialPasarela";
    logger.info(msgTx + Constantes.INICIO_METODO + metodo + Constantes.CHAR_CORCHETE_DERECHO);
    long tiempoInicio = System.currentTimeMillis();
    
    CredPasarelaBean response = new CredPasarelaBean();
    List<CredPasarelaCursorBean> listaCredenciales = new ArrayList<>();
    Connection connection = null;
    String jndi = prop.dbMotorpagosDatasourceJndi;
    String nombreDB = prop.dbMotorpagosNombre;
    String nombreSP = prop.dbMotorpagosSpConsultarCredencial;
    String owner = prop.dbMotorpagosOwner;
    String nombreCompletoSP = owner + Constantes.PUNTO + nombreSP;
    logger.info(msgTx + Constantes.TEXTOJNDI + jndi);
    logger.info(msgTx + Constantes.BD + nombreDB);
    logger.info(msgTx + Constantes.EJECUTANDO_SP + nombreCompletoSP);
    
    try {
      logger.info(msgTx + Constantes.PARAMINPUT);
      Gson prettyGson = new GsonBuilder().setPrettyPrinting().create();
      logger.info(msgTx + Constantes.MSG_DATOS_ENTRADA + prettyGson.toJson(input));
      
      connection = motorPagosJndiName.getConnection();
      
      SimpleJdbcCall jdbcCall = new SimpleJdbcCall(motorPagosJndiName)
          .withProcedureName(nombreSP)
          .withSchemaName(owner)
          .withoutProcedureColumnMetaDataAccess()
          .declareParameters(
              new SqlParameter("PI_COD_PORTAL", OracleTypes.NUMBER),
              new SqlParameter("PI_MED_PAGO", OracleTypes.NUMBER),
              new SqlParameter("PI_FLAG", OracleTypes.VARCHAR),
              new SqlParameter("PI_COD_PASARELA", OracleTypes.NUMBER),
              new SqlOutParameter(Constantes.PO_CURSOR, OracleTypes.CURSOR, (rs, rowNum) -> {
                CredPasarelaCursorBean bean = new CredPasarelaCursorBean();
                bean.setCrednPorCodigo(rs.getLong("credn_por_codigo"));
                bean.setCrednMpagCodigo(rs.getLong("credn_mpag_codigo"));
                bean.setCredvComercio(rs.getString("credv_comercio"));
                bean.setCredcTipoOp(rs.getString("credc_tipo_op"));
                bean.setCredvUsuario(rs.getString("credv_usuario"));
                bean.setCredvPassword(rs.getString("credv_password"));
                bean.setCredcFlag(rs.getString("credc_flag"));
                bean.setCrednEstado(rs.getLong("credn_estado"));
                bean.setLlavePublica(rs.getString("credv_llavepublica"));
                return bean;
              }),
              new SqlOutParameter(Constantes.PO_MSJERR, OracleTypes.VARCHAR)
          );
      
      MapSqlParameterSource params = new MapSqlParameterSource()
          .addValue("PI_COD_PORTAL", input.getCodPortal())
          .addValue("PI_MED_PAGO", input.getMedPago())
          .addValue("PI_FLAG", input.getFlag())
          .addValue("PI_COD_PASARELA", input.getCodPasarela());
      
      jdbcCall.getJdbcTemplate().getDataSource().setLoginTimeout(Integer.parseInt(prop.dbMotorpagosConexionTimeout));
      jdbcCall.getJdbcTemplate().setQueryTimeout(Integer.parseInt(prop.dbMotorpagosEjecucionTimeout));
      logger.info(msgTx + Constantes.TIME_CONECTION + prop.dbMotorpagosConexionTimeout);
      logger.info(msgTx + Constantes.TIME_EXECUTION + prop.dbMotorpagosEjecucionTimeout);
      
      
      Map<String, Object> resultMap = jdbcCall.execute(params);
      
      if (resultMap.get(Constantes.PO_CURSOR) != null) {
        listaCredenciales = (List<CredPasarelaCursorBean>) resultMap.get(Constantes.PO_CURSOR);
      }
      
      String msjErr = (String) resultMap.get(Constantes.PO_MSJERR);
      response.setMensajeError(msjErr);
      response.setCredenciales(listaCredenciales);
      
      CredPasarelaBean responseMasked = createMaskedResponse(response);
      Gson prettyGsonResponse = new GsonBuilder().setPrettyPrinting().create();
      logger.info(msgTx + Constantes.RESPONSE_RETORNAR + prettyGsonResponse.toJson(responseMasked));
      
      logger.info(msgTx + Constantes.PARAMOUTPUT);
      logger.info(msgTx + "Cantidad de credenciales: " + listaCredenciales.size());
      if (msjErr != null && !msjErr.isEmpty()) {
        logger.warn(msgTx + "Mensaje de error SP: " + msjErr);
      }
      
    } catch (Exception e) {
      ClaroUtil.capturarErrorDB(e, nombreCompletoSP, prop.dbMotorpagosNombre, prop.codigoIdt1, prop.codigoIdt2, prop.mensajeIdt1, prop.mensajeIdt2);
    } finally {
      ClaroUtil.cerrarConexiones(connection, new StringBuilder(nombreSP), msgTx);
      logger.info(msgTx + Constantes.FIN_METODO + metodo + Constantes.CHAR_CORCHETE_DERECHO);
      logger.info(msgTx + Constantes.TIEMPOTOTALPROCESO + (System.currentTimeMillis() - tiempoInicio) + Constantes.MILISEGUNDOS);
    }
    
    return response;
  }
  
  @Override
  public PasarelaPorCanalResponse consultarPasarelaPorCanal(String msgTx, String codCanal) throws DBException {
    String metodo = "consultarPasarelaPorCanal";
    logger.info(msgTx + Constantes.INICIO_METODO + metodo + Constantes.CHAR_CORCHETE_DERECHO);
    long tiempoInicio = System.currentTimeMillis();
    
    logger.info(msgTx + Constantes.PARAMINPUT);
    logger.info(msgTx + Constantes.MSG_DATOS_ENTRADA + "codCanal: " + codCanal);
    
    PasarelaPorCanalResponse response = new PasarelaPorCanalResponse();
    Connection connection = null;
    String nombreSP = prop.dbMotorpagosSpConsPasarela;
    String owner = prop.dbMotorpagosOwner;
    String nombreCompletoSP = owner + Constantes.PUNTO + nombreSP;
    
    try {
      connection = motorPagosJndiName.getConnection();
      
      SimpleJdbcCall jdbcCall = new SimpleJdbcCall(motorPagosJndiName)
          .withProcedureName(nombreSP)
          .withSchemaName(owner)
          .withoutProcedureColumnMetaDataAccess()
          .declareParameters(
              new SqlParameter("PI_COD_CANAL", OracleTypes.VARCHAR),
              new SqlOutParameter(Constantes.PO_PASARELLA, OracleTypes.NUMBER),
              new SqlOutParameter(Constantes.PO_MSJERR, OracleTypes.VARCHAR)
          );
      
      MapSqlParameterSource params = new MapSqlParameterSource()
          .addValue("PI_COD_CANAL", codCanal);
      
      jdbcCall.getJdbcTemplate().getDataSource().setLoginTimeout(Integer.parseInt(prop.dbMotorpagosConexionTimeout));
      jdbcCall.getJdbcTemplate().setQueryTimeout(Integer.parseInt(prop.dbMotorpagosEjecucionTimeout));
      
      Map<String, Object> resultMap = jdbcCall.execute(params);
      
      if (resultMap.get("PO_PASARELLA") != null) {
        response.setPasarela(((Number) resultMap.get(Constantes.PO_PASARELLA)).longValue());
      }
      response.setMensajeError((String) resultMap.get(Constantes.PO_MSJERR));
      
      Gson prettyGsonResponse = new GsonBuilder().setPrettyPrinting().create();
      logger.info(msgTx + Constantes.RESPONSE_RETORNAR + prettyGsonResponse.toJson(response));
      
      logger.info(msgTx + Constantes.PARAMOUTPUT);
      if (response.getMensajeError() != null && !response.getMensajeError().isEmpty()) {
        logger.warn(msgTx + "Mensaje de error SP: " + response.getMensajeError());
      }
      
    } catch (Exception e) {
      ClaroUtil.capturarErrorDB(e, nombreCompletoSP, prop.dbMotorpagosNombre, prop.codigoIdt1, prop.codigoIdt2, prop.mensajeIdt1, prop.mensajeIdt2);
    } finally {
      ClaroUtil.cerrarConexiones(connection, new StringBuilder(nombreSP), msgTx);
      logger.info(msgTx + Constantes.FIN_METODO + metodo + Constantes.CHAR_CORCHETE_DERECHO);
      logger.info(msgTx + Constantes.TIEMPOTOTALPROCESO + (System.currentTimeMillis() - tiempoInicio) + Constantes.MILISEGUNDOS);
    }
    
    return response;
  }
  
  private CredPasarelaBean createMaskedResponse(CredPasarelaBean response) {
    if (response == null) {
      return null;
    }
    
    CredPasarelaBean maskedResponse = new CredPasarelaBean();
    maskedResponse.setMensajeError(response.getMensajeError());
    
    if (response.getCredenciales() != null) {
      List<CredPasarelaCursorBean> maskedCredenciales = new ArrayList<>();
      for (CredPasarelaCursorBean credencial : response.getCredenciales()) {
        CredPasarelaCursorBean maskedCredencial = new CredPasarelaCursorBean();
        maskedCredencial.setCrednPorCodigo(credencial.getCrednPorCodigo());
        maskedCredencial.setCrednMpagCodigo(credencial.getCrednMpagCodigo());
        maskedCredencial.setCredvComercio(Constantes.PARAMETRO_SENSIBLE);
        maskedCredencial.setCredcTipoOp(credencial.getCredcTipoOp());
        maskedCredencial.setCredvUsuario(Constantes.PARAMETRO_SENSIBLE);
        maskedCredencial.setCredvPassword(Constantes.PARAMETRO_SENSIBLE);
        maskedCredencial.setCredcFlag(credencial.getCredcFlag());
        maskedCredencial.setCrednEstado(credencial.getCrednEstado());
        maskedCredencial.setLlavePublica(Constantes.PARAMETRO_SENSIBLE);
        maskedCredenciales.add(maskedCredencial);
      }
      maskedResponse.setCredenciales(maskedCredenciales);
    }
    
    return maskedResponse;
  }
  
}
