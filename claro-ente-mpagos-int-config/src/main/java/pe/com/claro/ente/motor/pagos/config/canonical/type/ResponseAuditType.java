package pe.com.claro.ente.motor.pagos.config.canonical.type;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResponseAuditType {
  
  private String idTransaccion;
  private String codigoRespuesta;
  private String mensajeRespuesta;
  
}
