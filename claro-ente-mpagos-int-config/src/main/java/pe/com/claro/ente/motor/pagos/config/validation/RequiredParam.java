package pe.com.claro.ente.motor.pagos.config.validation;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Constraint(validatedBy = RequiredParamValidator.class)
public @interface RequiredParam {
  String message() default "Parametro obligatorio";
  
  Class<?>[] groups() default {};
  
  Class<? extends Payload>[] payload() default {};
}
