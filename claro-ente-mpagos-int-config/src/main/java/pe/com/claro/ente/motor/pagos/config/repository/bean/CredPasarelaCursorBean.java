package pe.com.claro.ente.motor.pagos.config.repository.bean;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CredPasarelaCursorBean {
  
  private Long crednPorCodigo;
  private Long crednMpagCodigo;
  private String credvComercio;
  private String credcTipoOp;
  private String credvUsuario;
  private String credvPassword;
  private String credcFlag;
  private Long crednEstado;
  private String llavePublica;
}
