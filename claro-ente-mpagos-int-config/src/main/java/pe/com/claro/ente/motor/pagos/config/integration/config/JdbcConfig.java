package pe.com.claro.ente.motor.pagos.config.integration.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.lookup.JndiDataSourceLookup;

import javax.sql.DataSource;

@Configuration
public class JdbcConfig {
  
  @Value("${spring.datasource.jndi.bd.motorpagos}")
  private String motorPagosJndiName;
  
  private JndiDataSourceLookup lookup = new JndiDataSourceLookup();
  
  @Bean(name = "motorPagosJndiName", destroyMethod = "")
  public DataSource dataSourceCobs() {
    return lookup.getDataSource(motorPagosJndiName);
  }
}
