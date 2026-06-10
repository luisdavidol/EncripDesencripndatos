package pe.com.claro.ente.motor.pagos.config.repository.bean;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PasarelaPorCanalResponse {
  private Long pasarela;
  private String mensajeError;
}
