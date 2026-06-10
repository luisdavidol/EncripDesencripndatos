package pe.com.claro.ente.motor.pagos.config.canonical.response;

import lombok.Getter;
import lombok.Setter;
import pe.com.claro.ente.motor.pagos.config.canonical.type.ListaOpcional;
import pe.com.claro.ente.motor.pagos.config.canonical.type.ResponseAuditType;
import pe.com.claro.ente.motor.pagos.config.canonical.type.ResponseValidaPasarelaDataType;


import java.util.List;

@Getter
@Setter
public class ValidaPasarelaResponse {
  
  private ResponseAuditType responseAudit;
  private ResponseValidaPasarelaDataType responseData;
  private List<ListaOpcional> listaOpcional;
  
}
