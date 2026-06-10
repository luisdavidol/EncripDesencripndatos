package pe.com.claro.ente.motor.pagos.config.common.exception;

public class CacheLoadException extends RuntimeException {
  private static final long serialVersionUID = 1L;
  private String nombreCache;
  
  public CacheLoadException(String mensaje, String nombreCache, Throwable causa) {
    super(mensaje, causa);
    this.nombreCache = nombreCache;
  }
  
  public String getNombreCache() {
    return nombreCache;
  }
  
  public void setNombreCache(String nombreCache) {
    this.nombreCache = nombreCache;
  }
}
