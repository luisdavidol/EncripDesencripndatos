package pe.com.claro.ente.motor.pagos.config.repository;

import pe.com.claro.ente.motor.pagos.config.common.exception.DBException;
import pe.com.claro.ente.motor.pagos.config.repository.bean.ConsultarCredencialPasarelaInput;
import pe.com.claro.ente.motor.pagos.config.repository.bean.CredPasarelaBean;
import pe.com.claro.ente.motor.pagos.config.repository.bean.PasarelaPorCanalResponse;

public interface MotorPagosDao {
  
  CredPasarelaBean consultarCredencialPasarela(String msgTx, ConsultarCredencialPasarelaInput input) throws DBException;
  PasarelaPorCanalResponse consultarPasarelaPorCanal(String msgTx, String codCanal) throws DBException;
}
