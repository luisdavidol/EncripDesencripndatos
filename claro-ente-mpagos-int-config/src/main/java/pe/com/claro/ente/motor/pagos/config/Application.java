package pe.com.claro.ente.motor.pagos.config;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan({"pe.com.claro.ente.motor.pagos.config"})

public class Application {
  
  public static void main(String[] args) {
    SpringApplication.run(Application.class, args);
  }
}
