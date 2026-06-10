package pe.com.claro.ente.motor.pagos.config.canonical.request;

import lombok.Getter;
import lombok.Setter;
import pe.com.claro.ente.motor.pagos.config.validation.RequiredParam;

@Getter
@Setter
public class ValidaPasarelaRequest {
  
  @RequiredParam(message = "Par\u00e1metro obligatorio.")
  private String codigoPortal;
  
}
