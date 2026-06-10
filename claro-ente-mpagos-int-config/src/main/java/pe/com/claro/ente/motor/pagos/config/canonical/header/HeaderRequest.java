package pe.com.claro.ente.motor.pagos.config.canonical.header;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class HeaderRequest {
  private String idTransaccion;
  private String msgid;
  private String timestamp;
  private String userId;
  private String accept;
  private String canal;
  
  public HeaderRequest(String idTransaccion, String msgid, String timestamp, String userId,
                       String accept, String canal) {
    super();
    this.idTransaccion = idTransaccion;
    this.msgid = msgid;
    this.timestamp = timestamp;
    this.userId = userId;
    this.accept = accept;
    this.canal = canal;
  }
  
  public HeaderRequest() {
  }
  
}
