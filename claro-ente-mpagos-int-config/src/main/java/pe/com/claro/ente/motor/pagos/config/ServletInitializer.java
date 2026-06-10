package pe.com.claro.ente.motor.pagos.config;

import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import pe.com.claro.ente.motor.pagos.config.common.property.Constantes;


import java.io.File;
import java.util.Properties;

public class ServletInitializer extends SpringBootServletInitializer {
  
  static Properties getProperties() {
    Properties props = new Properties();
    String pathClaroProp = System.getProperty(Constantes.PROPERTIESKEY) + Constantes.NOMBRERECURSO + File.separator
        + Constantes.PROPERTIESEXTERNOS;
    props.put("spring.config.location", "file:" + pathClaroProp);
    return props;
  }
  
  @Override
  protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
    return application.sources(Application.class).properties(getProperties());
  }
}
