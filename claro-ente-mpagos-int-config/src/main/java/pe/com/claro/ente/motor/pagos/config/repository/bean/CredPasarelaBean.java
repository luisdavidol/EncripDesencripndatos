package pe.com.claro.ente.motor.pagos.config.repository.bean;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CredPasarelaBean {
  
  private String mensajeError;
  private List<CredPasarelaCursorBean> credenciales;
}
