package pe.com.claro.ente.motor.pagos.config.common.exception;

public class WSException extends BaseException {
  
  private static final long serialVersionUID = -4874285012436452747L;
  private String nombreServicio;
  
  public WSException(Exception exception) {
    super(exception);
  }
  
  public WSException(WSException exception) {
    super(exception);
  }
  
  public WSException(String message, Exception exception) {
    super(message, exception);
  }
  
  public WSException(String codError, String message, Exception exception) {
    super(codError, message, exception);
  }
  
  public WSException(String codError, String message, String nombreWS, Exception exception) {
    super(codError, message, exception);
    this.nombreServicio = nombreWS;
  }
  
  public WSException(String codError, String message) {
    super(codError, message);
  }
  
  public WSException(String message, Throwable exception) {
    super(message, (Exception) exception);
  }
  
  public WSException(String message) {
    super(message);
  }
  
  public String getNombreServicio() {
    return nombreServicio;
  }
  
  public void setNombreServicio(String nombreServicio) {
    this.nombreServicio = nombreServicio;
  }
}
