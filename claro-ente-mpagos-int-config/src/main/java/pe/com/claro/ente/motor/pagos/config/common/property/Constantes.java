package pe.com.claro.ente.motor.pagos.config.common.property;

public class Constantes {
  
  public final static int API_RESPONSE_CODE_200 = 200;
  public static final String PARAMETRO_CALL = "{call ";
  public static final String CONEXION_CERRADA_EXITOSAMENTE_CONN = " ************* Conexion Cerrada exitosamente ************* ";
  public static final String ERROR_CERRAR_RECURSOS_SP = "******** Error al cerrar los recursos usados en la ejecucion del SP : ";
  public static final String PARA_MAYOR_DETALLE_ORIGINAL = ", para mayor detalle ver la excepción original: ";
  public static final String ORACLEDRIVER = "oracle.jdbc.driver.OracleDriver";
  public final static int API_RESPONSE_CODE_400 = 400;
  public static final String SEPARADOR_DOS_LLAVES = "{}{}";
  public static final String IDTX = "[idTx=";
  public static final String LOG_HEADER = "Header Request: ";
  public static final String LOG_REQUEST = "Body Request: ";
  public static final String STACK_ERROR = " StackError ";
  public static final String MILISEGUNDOSS = " milisegundos ]";
  public static final String REEMPLAZAR_TRES_LLAVES = "{}{}{}";
  public static final String OUT_METODO = "] ===============";
  public final static String API_RESPONSE1_MESSAGE = "Resultado exitoso";
  public final static String API_RESPONSE2_MESSAGE = "Tipos de operación no encontradas";
  public final static String API_RESPONSE3_MESSAGE = "Error ocurrido en BD";
  public static final String RESPUESTA_SERVICIO = " Datos de Respuesta del Servicio : $response";
  public static final String EX_CODIGO_RESPUESTA = " Exception - CodigoRespuesta: ";
  public static final String EX_MENSAJE_RESPUESTA = " Exception - MensajeRespuesta: ";
  public static final String INICIO_ACT = "------- [INICIO ACTIVIDAD]: ";
  public static final String ERROR_MENSAJE = " [ERROR]: ";
  public static final String SEPARADOR_ACTIVIDAD = " -------";
  public static final String FIN_ACT = "------- [FIN ACTIVIDAD]: ";
  public static final String ACT_RETORNO_METODO = "3. Retorno del metodo";
  public static final String PARAMETROSHEADER = " Header Request: ";
  public static final String PARAMETROSBODY = " Body Request: ";
  public static final String INDICE = "INDICE[";
  public static final String CERRAR_CORCHETE = "] => ";
  /* Repository */
  public final static String PERSISTENCE_CONTEXT = "persistence-timeai";
  
  /* ENCODING */
  public static final String DEFAULTENCODINGPROPERTIES = "ISO-8859-1";
  public static final String DEFAULTENCODINGAPI = "UTF-8";
  
  public static final String P_PATH = "PATH: ";
  public static final String REQUEST_HEADER = " RequestHeader: ";
  public static final String REQUEST_BODY = " RequestBody: ";
  public static final String RESPONSE_HEADER = " ResponseHeader: ";
  public static final String RESPONSE_BODY = " ResponseBody: ";
  
  /* RESTBUtilitarios */
  public final static String RAWTYPES = "rawtypes";
  public final static String UNCHECKED = "unchecked";
  public final static String ERROR_JAXB_CONTEXT = "Error creando JAXBContext: ";
  public final static String ERROR_PARSE_XML = "Error parseando object to xml: ";
  public final static String HEADER_PARAM_ID_TRANSACCION = "idTransaccion";
  public final static String HEADER_PARAM_MSG_ID = "msgid";
  public final static String HEADER_PARAM_TIMESTAMP = "timestamp";
  public final static String HEADER_PARAM_USER_ID = "userId";
  public final static String HEADER_PARAM_ACCEPT = "accept";
  public final static String HEADER_PARAM_APLICACION = "aplicacion";
  public final static String HEADER_PARAM_IPAPLICACION = "ipAplicacion";
  public final static String ID_TXT = " idTx=";
  public final static String MSG_ID = "msgId";
  public final static String TIMESTAMP = "timestamp";
  public final static String ACCEPT = "accept";
  public final static String INI_CORCHETE = "[";
  public final static String FIN_CORCHETE = "] ";
  public final static String ESPACIO_FIN_CORCHETE = " ] ";
  public final static String GUION = "-";
  public final static String INICIO_METODO = "[ INICIO de método ";
  public final static String DATOS_ENTRADA = " Datos REQUEST: \n ";
  public final static String INI_CORCHETE1 = " 1. [";
  public final static String RESPONSE_RETORNAR = " RESPONSE a retornar: \n ";
  public final static String FIN_METODO = "[ FIN de método ";
  public final static String TIEMPO_TOTAL = " ] Tiempo total de proceso (ms):";
  public final static String MILISEG = " milisegundos.";
  public final static String VERSION_HTTP = "Version-HTTP";
  public final static String METODO_BUSCAR_TIPO_OPERACION = "buscarTipoOperacion";
  public final static String METODO_BUSCAR_TIPO_OPERACION_REP = "buscarTipoOperacion - REPOSITORY";
  public final static String EJECUTANDO = " Ejecutando: ";
  public final static String DESCRIPC_TIPOSOPERACION = "Consultar tipos de operaciones habilitados";
  public final static int VALOR_CERO = 0;
  public final static String ERROR_EXCEPCION = "ERROR: [Exception] ";
  public final static String CONSULTANDO_BD = "Consultando BD {";
  public final static String CON_JNDI = " }, con JNDI = [ {";
  public final static String EJECUTANDO_SP = "Ejecutando SP : ";
  public final static String INVOCACION_CON_EXITO = "Se consultó con éxito: ";
  public final static String PARAMETROS_OUTPUT = "PARAMETROS [OUPUT]: ";
  public final static String CANTIDAD_REGISTROS = "cantidad de registros: ";
  public final static String PUNTO_ESPACIO = ". ";
  public final static String CIERRA_LLAVES_BD = "} ]";
  
  public static final String NOMBREDB = "[nombreBD]";
  public static final String MSJERROR = "[msjError]";
  
  public static final String COMPONENTE = "Componente: ";
  public static final String METODO = "Metodo: ";
  public static final String URL = "URL: ";
  
  public static final int CERO = 0;
  public static final int UNO = 1;
  public static final int DOS = 2;
  public static final int TRES = 3;
  public static final String HOY = "hoy";
  public static final String TEXTOVACIO = "";
  public static final String ZERO = "0";
  public static final String S_UNO = "1";
  public static final String S_TRES = "3";
  /* Excepciones */
  public static final String EXCEPCION_REST = " Excepcion ocurrida en la WS - REST ";
  public static final String EXCEPTION_WS_TIMEOUT_01 = "Timeout";
  public static final String EXCEPTION_WS_TIMEOUT_02 = "SocketTimeoutException";
  public static final String EXCEPTION_WS_NO_DISPONIBLE_01 = "RemoteAccessException";
  public static final String EXCEPTION_WS_NO_DISPONIBLE_02 = "404";
  public static final String EXCEPTION_WS_NO_DISPONIBLE_03 = "WebServiceException";
  public static final String EXCEPTION_WS_NO_DISPONIBLE_04 = "ConnectException";
  public static final String EXCEPTION_WS_NO_DISPONIBLE_05 = "Connection refused";
  
  public static final String CONNECT_TIMEOUT = "com.sun.xml.internal.ws.connect.timeout";
  public static final String REQUEST_TIMEOUT = "com.sun.xml.internal.ws.request.timeout";
  public static final String EX_CON_CORCHETE = "[$ex]";
  public static final String VARIABLE_DB = "$bd";
  public static final String VARIABLE_SP = "$sp";
  
  public static final String NOMBREMETODO1 = "consultarPaquetesDisponibles";
  public static final String NOMBREMETODO2 = "ejecutarCompra";
  public static final String NOMBREMETODO3 = "recibirRptaCompra";
  public static final String NOMBREMETODOENVIARSMS = "Enviar SMS";
  public static final String HEADER_REQUEST = " Header Request: ";
  public static final String BODY_REQUEST = " Body Request: ";
  public static final String SALTO_LINEA = "\n";
  public static final String VALIDACIONPARAMETROSCORRECTOS = " Validacion correcta de parametros de entrada";
  public static final String VALIDACIONPARAMETROSINCORRECTOS = " Parametros de entrada no cumple validacion";
  public static final String RESPUESTA = "RESPUESTA: ";
  public static final String MILISEGUNDOS = "milisegundos";
  public static final String RESPONSE = "$response";
  public static final String ERROR_EXCEPTION = " [Error Exception]: ";
  public static final String MENSAJE = "mensaje";
  public static final String CHARSET = ";charset=UTF-8";
  
  public static final String SQLTIMEOUTWS = "java.net.SocketTimeoutException";
  public static final String TIMEOUTEXCEPTION2 = "Timed out";
  public static final int STATUS_TIME_OUT = 504;
  public static final int STATUS_DISPONIBILIDAD = 404;
  public static final String TEXTOESPACIO = " ";
  public static final String TIPO_LINEA_POSTPAGO = "2";
  public static final String TIPO_COMPRA_FACTURADA = "1";
  public static final String TIPO_COMPRA_PREPAGADA = "0";
  public static final String BOLSA_TYPE_ID = "7000";
  public static final String STRING_UNO = "1";
  public static final String POSTPAGO = "2";
  public static final String TEXTOURLSERVICIO = " Url Servicio : ";
  public static final String CONNECTINTERNALTIMEOUT = "com.sun.xml.internal.ws.connect.timeout";
  public static final String REQUESTINTERNALTIMEOUT = "com.sun.xml.internal.ws.request.timeout";
  public static final String NOMBREWS = "$nombre_WS";
  public static final String NOMBREURL = "$nombre_URL";
  public static final String KCODERROR = "K_CODERROR";
  public static final String KMSGERROR = "K_MSGERROR";
  public static final String CORCHETE_IZQ = "[";
  public static final String CORCHETE_DER = "]";
  public static final CharSequence TIMEOUT = "TIMEOUT";
  public static final String USRID = "userId";
  public static final String NOMBRE_WS = "$nombre_WS";
  public static final String NOMBRE_METODO = "$nombre_metodo";
  public static final String IN_ID_TX_APP = "IN_ID_TX_APP";
  public static final String IN_ID_TX_INTERNO = "IN_ID_TX_INTERNO";
  public static final String IN_NRO_ACUERDO = "IN_NRO_ACUERDO";
  public static final String IN_ETAPA_ERROR = "IN_ETAPA_ERROR";
  public static final String IN_DESCRIPCION_ERROR = "IN_DESCRIPCION_ERROR";
  public static final String IN_ESTADO = "IN_ESTADO";
  public static final String IN_APLICACION = "IN_APLICACION";
  public static final String OUT_COD_RPTA = "OUT_COD_RPTA";
  public static final String OUT_MSG_RPTA = "OUT_MSG_RPTA";
  public static final String IN_IP_APLICACION = "IN_IP_APLICACION";
  public static final String IN_USR_APLICACION = "IN_USR_APLICACION";
  public static final String IN_TIPO_TRANSACCION = "IN_TIPO_TRANSACCION";
  public static final String OUT_ID_TX_INTERNO = "OUT_ID_TX_INTERNO";
  public static final String OUT_CURSOR = "OUT_CURSOR";
  public static final String ID_TX_INTERNO = "ID_TX_INTERNO";
  public static final String TIPO_TRANSACCION = "TIPO_TRANSACCION";
  public static final String XML_DATOS = "XML_DATOS";
  public static final String ESTADO = "ESTADO";
  public static final String ETAPA_ERROR = "ETAPA_ERROR";
  public static final String ETAPA_NRO_INTENTOS = "ETAPA_NRO_INTENTOS";
  public static final String NRO_ACUERDO = "NRO_ACUERDO";
  public static final String ID_ORDEN = "ID_ORDEN";
  public static final String PUNTO = ".";
  public static final String TEXTOBD = " BD : ";
  public static final String TEXTO_JNDI = " JNDI : ";
  public static final String TEXTOOWNER = " OWNER : ";
  public static final String TEXTOPROCEDURE = " PROCEDURE : ";
  public static final String CONSULTAINICIO = " Consulta Inicio : ";
  public static final String CALL = "call ";
  public static final String PARAMINPUT = " PARAMETROS [INPUT]: ";
  public static final String PARAMOUTPUT = " PARAMETROS [OUTPUT]: ";
  public static final String CONSULTAEXITO = " Consulta Exitosa";
  public static final String IN_XML_DATOS = "IN_XML_DATOS";
  public static final String IGUAL = "=";
  public static final String S_DOS = "2";
  public static final String EJECUCIONEXITOSA = "Ejecucion Exitosa";
  public static final String TEXTO = "TEXTO";
  public static final String OBJETO = "OBJETO";
  public static final String PIPE = "\\|";
  public static final String TRUE = "true";
  public static final String FACT = "FACT";
  public static final String PREP = "PREP";
  
  public static final String ERROR_EJECUCION_SP = " Error en la ejecucion del SP : ";
  public static final String TIMEOUTEXCEPTION = "Timeout";
  public static final String PERSISTENCEEXCEPTION = "javax.persistence.PersistenceException";
  public static final String HIBERNATEJDBCEXCEPTION = "The application must supply JDBC connections";
  public static final String GENERICJDBCEXCEPTION = "org.hibernate.exception";
  public static final String CODE = " [CODE]= ";
  public static final String MSG = " [MSG]= ";
  public static final String PO_CURSOR = "PO_CURSOR";
  public static final String PO_PASARELLA = "PO_PASARELLA";
  public static final String PO_MSJERR = "PO_MSJERR";

  public static final String EXCEPCION_SOAP = " Excepcion ocurrida en la WS - SOAP ";
  public static final String SQLTIMEOUTEXCEPTION = "SQLTimeoutException";
  public static final String JAXWSOAPFAULTEXCEPTION = "JaxWsSoapFaultException";
  
  public static final String IDTRANSACCIONSRC = "idTransaccionSrc";
  public static final String IDTRANSACCION = "idTransaccion";
  public static final String CODIGOAPLICACION = "codigoAplicacion";
  public static final String NOMBREAPLICACION = "nombreAplicacion";
  public static final String IPAPLICACION = "ipAplicacion";
  public static final String USRAPLICACION = "usrAplicacion";
  public static final String CANAL = "canal";
  public static final String WSIP = "wsIp";
  public static final String USER_PWD = "userPwd";
  public static final String CONTENTTYPE = "Content-Type";
  public static final String STRING_CERO = "0";
  public static final String VACIO = "";
  public static final String APPLICATION_JSON = "application/json";
  
  public static final String BASEPATH_CONTROLLER = "/api/ente/mpagos/config/v1.0.0";

  
  public static final String NOMBRERECURSO = "claro-ente-mpagos-int-config";
  public static final String PROPERTIESKEY = "claro.properties";
  public static final String PROPERTIESEXTERNOS = "application.properties";
  

  
  public static final String CHAR_CORCHETE_IZQUIERDO = " [";
  public static final String CHAR_CORCHETE_DERECHO = "]";
  
  public static final String STRING_DOSPUNTOS = ":";
  public static final String SEPARADOR = "-----------------------------------------------------------------------------";
  public static final String PREFIJO51 = "^51";
  public static final String INDRELANZA = "INDRELANZA";
  public static final String VALIDACION_FLAG_SMS = "Flag SMS Properties: ";
  public static final String VALIDACION_FLAG_CONSTANTE = "Flag SMS Constante: ";
  public static final String VALIDACION_FLAG_SMS_TRUE = "enviar SMS...";
  
  public static final String LOG1 = "{}";
  public static final String LOG2 = "{}{}";
  public static final String LOG3 = "{}{}{}";
  public static final String LOG4 = "{}{}{}{}";
  public static final String SEPARADOR_DOBLE = "=========================================================================================";
  public static final String INICIO_ACTIVIDAD = " INICIO ACTIVIDAD: ";
  public static final String FIN_ACTIVIDAD = " FIN ACTIVIDAD: ";
  public static final String ACT_1_VALIDAR_PARAMETROS = "[1. Validar parámetros de entrada]";
  public static final String ACT_2_GENERAR_TOKEN = "[2. Generar Token APIM]";
  public static final String ACT_3_IZIPAY = "[3. Generar token Izipay]";
  public static final String ACT_2_CONSULTAR_CONFIGURACION = "[2. Consultar configuración]";
  public static final String ACT_2_CONSULTAR_PASARELA_PAGO = "[2. Consultar pasarela de pagos]";

  
  public final static String ESPACIO = " ";
  public final static String TEXTO_VACIO = "";
  public static final String FORMATOFECHADEFAULT = "dd/MM/yyyy HH:mm:ss";
  public static final String FORMATOFECHACABECERA_REST = "yyyy-MM-dd'T'HH:mm:ss'Z'";
  public static final String FORMATOFECHADEFAULT2 = "yyyy-MM-dd HH:mm:ss";
  public static final String FORMATOFECHADEFAULT3 = "dd-MM-yyyy HH:mm:ss";
  
  public final static String MENSAJEOK = "OK";
  public final static String MENSAJENOOK = "NON-OK";
  
  public final static String DETALLE = "DETALLE";
  public final static String ERROR_TRANSFORMACION = "Error Inesperado de Transformacion";
  
  public static final String CANALDATATRANSACCION = "canal";
  public static final String USRAPLICACIONDATATRANSACCION = "usuarioAplicacion";
  public static final String IDTRANSACCIONDATATRANSACCION = "idTransaccion";
  public static final String IDNEGOCIODATATRANSACCION = "idNegocio";
  public static final String CSIDATATRANSACCION = "csId";
  
  public static final String ERROR = "ERROR";
  
  
  public final static String STRING_VACIO = "";

  public static final String TIPO_TOTAL_PROCESO = "{0} Tiempo TOTAL Proceso: [{1} milisegundos ]";

  public static final String REGISTRAR_INSCRIPCION = "/registrarInscripcion";
  public static final String INICIAR_PAGO = "/iniciarPago";
  public static final String VALIDA_PASARELA = "/validaPasarela";
  public static final String CONSULTAR_CONFIGURACION = "/consultarConfiguracion";

  
  public static final String NOMBRE_SERVICIO = "Servicio: ";
  public static final String METODO_SERVICIO = "Metodo: ";
  public static final String URL_SERVICIO = "Url Servicio: ";
  public static final String CONEX_TIMEOUT = "Tiempo de conexion: ";
  public static final String EJEC_TIMEOUT = "Tiempo de ejecucion: ";
  public static final String NAMEHEADERAPPACCESSTOKEN = "access_token";
  public static final String NAMEHEADERAPPTRANSACTIONID = "transactionId";
  
  public static final String EXCEPTIONTEXT = " Excepcion ocurrida en la BD {";
  public static final String TEXTOERRORTIMEOUT = "[Error De TimeOut en: ";
  public static final String TEXTOERRORDISPONIBILIDAD = "[Error De Disponibilidad en: ";
  
  public static final String PARAMETRO_SENSIBLE = "***************";
  
  public static final String TIEMPOTOTALPROCESO = "Tiempo TOTAL del proceso: %s ms";
  
  public static final String MSG_DATOS_ENTRADA = " Datos de entrada: ";
  public static final String TEXTOJNDI = " JNDI : ";
  public static final String BD = " BD : ";
  
  public static final String TIME_CONECTION = "[TimeConection] ";
  public static final String TIME_EXECUTION = "[TimeExecution] ";
  
}
