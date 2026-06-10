package pe.com.claro.ente.motor.pagos.config.canonical.type;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ConsultarConfiguracionResponseDataType {
  
  private String codigoComercio;
  private String usuarioPasarela;
  private String contraPasarela;
  private String llavePublica;
  
}
