package pe.com.claro.ente.motor.pagos.config.validation;

import org.springframework.stereotype.Component;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

@Component
public class RequiredParamValidator implements ConstraintValidator<RequiredParam, String> {
  
  @Override
  public void initialize(RequiredParam param) {
    //Metodo sobreescrito por defecto.
  }
  
  @Override
  public boolean isValid(String value, ConstraintValidatorContext context) {
    return value != null && !value.isEmpty();
  }
  
}
