package pe.com.claro.ente.motor.pagos.config.repository.bean;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ConsultarCredencialPasarelaInput {
  
  private Long codPortal;
  private Long medPago;
  private String flag;
  private Long codPasarela;
}
