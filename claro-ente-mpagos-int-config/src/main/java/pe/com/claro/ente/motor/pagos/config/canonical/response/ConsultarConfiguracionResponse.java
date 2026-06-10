package pe.com.claro.ente.motor.pagos.config.canonical.response;

import lombok.Getter;
import lombok.Setter;
import pe.com.claro.ente.motor.pagos.config.canonical.type.ConsultarConfiguracionResponseDataType;
import pe.com.claro.ente.motor.pagos.config.canonical.type.ListaOpcional;
import pe.com.claro.ente.motor.pagos.config.canonical.type.ResponseAuditType;

import java.util.List;

@Getter
@Setter
public class ConsultarConfiguracionResponse {
  
  private ResponseAuditType responseAudit;
  private ConsultarConfiguracionResponseDataType responseData;
  private List<ListaOpcional> listaOpcional;
  
}
