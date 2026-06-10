package pe.com.claro.ente.motor.pagos.config.common.property;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PropertiesExternos {
  
  @Value("${codigo.idf.0.consultar.configuracion}")
  public String codigoIdf0ConsultarConfiguracion;
  
  @Value("${codigo.idf.1.consultar.configuracion}")
  public String codigoIdf1ConsultarConfiguracion;
  
  @Value("${codigo.idf.2.consultar.configuracion}")
  public String codigoIdf2ConsultarConfiguracion;
  
  @Value("${mensaje.idf.0.consultar.configuracion}")
  public String mensajeIdf0ConsultarConfiguracion;
  
  @Value("${mensaje.idf.1.consultar.configuracion}")
  public String mensajeIdf1ConsultarConfiguracion;
  
  @Value("${mensaje.idf.2.consultar.configuracion}")
  public String mensajeIdf2ConsultarConfiguracion;
  
  @Value("${codigo.idf.0.valida.pasarela}")
  public String codigoIdf0ValidaPasarela;
  
  @Value("${codigo.idf.1.valida.pasarela}")
  public String codigoIdf1ValidaPasarela;
  
  @Value("${codigo.idf.2.valida.pasarela}")
  public String codigoIdf2ValidaPasarela;
  
  @Value("${mensaje.idf.0.valida.pasarela}")
  public String mensajeIdf0ValidaPasarela;
  
  @Value("${mensaje.idf.1.valida.pasarela}")
  public String mensajeIdf1ValidaPasarela;
  
  @Value("${mensaje.idf.2.valida.pasarela}")
  public String mensajeIdf2ValidaPasarela;
  
  @Value("${codigo.idt.1}")
  public String codigoIdt1;
  @Value("${mensaje.idt.1}")
  public String mensajeIdt1;
  @Value("${codigo.idt.2}")
  public String codigoIdt2;
  @Value("${mensaje.idt.2}")
  public String mensajeIdt2;
  @Value("${codigo.idt.3}")
  public String codigoIdt3;
  @Value("${mensaje.idt.3}")
  public String mensajeIdt3;
  

  
  @Value("${spring.datasource.jndi.bd.motorpagos}")
  public String dbMotorpagosDatasourceJndi;
  @Value("${db.motorpagos.owner}")
  public String dbMotorpagosOwner;
  @Value("${db.motorpagos.sp.consultar.credencial}")
  public String dbMotorpagosSpConsultarCredencial;
  @Value("${db.motorpagos.sp.cons.pasarela}")
  public String dbMotorpagosSpConsPasarela;
  @Value("${db.motorpagos.nombre}")
  public String dbMotorpagosNombre;
  @Value("${db.motorpagos.conexion.timeout}")
  public String dbMotorpagosConexionTimeout;
  @Value("${db.motorpagos.ejecucion.timeout}")
  public String dbMotorpagosEjecucionTimeout;

  @Value("${llave.desencriptacion.credenciales}")
  public String llaveDesecriptacionCredenciales;
  
}
