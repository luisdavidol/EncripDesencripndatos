package pe.com.claro.ente.motor.pagos.config.common.exception;

public class DBException extends BaseException {

  private static final long serialVersionUID = -7482288873992395827L;

  public DBException(String code, String message, Exception exception) {
    super(code, message, exception);
  }

  public DBException(String code, String message, String messageDeveloper, Exception exception, int status) {
    super(code, message, messageDeveloper, exception, status);
  }

  public DBException(String code, String message, String messageDeveloper, Exception exception, int status,
                     String insumo) {
    super(code, message, messageDeveloper, exception, status, insumo);
  }
}
