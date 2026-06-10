package pe.com.claro.ente.motor.pagos.config.canonical.request;

import lombok.Getter;
import lombok.Setter;
import pe.com.claro.ente.motor.pagos.config.canonical.type.ListaOpcional;
import pe.com.claro.ente.motor.pagos.config.validation.RequiredParam;

import java.util.List;


@Getter
@Setter
public class ConsultarConfiguracionRequest {
  
  @RequiredParam(message = "Par\u00e1metro obligatorio.")
  private String medioPago;
  @RequiredParam(message = "Par\u00e1metro obligatorio.")
  private String codigoPortal;
  @RequiredParam(message = "Par\u00e1metro obligatorio.")
  private String flag;
  @RequiredParam(message = "Par\u00e1metro obligatorio.")
  private String codigoPasarela;
  
  private List<ListaOpcional> listaOpcional;
  
  
}
