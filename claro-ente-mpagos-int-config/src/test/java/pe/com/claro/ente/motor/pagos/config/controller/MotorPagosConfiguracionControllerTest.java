package pe.com.claro.ente.motor.pagos.config.controller;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;
import org.springframework.validation.BindingResult;
import pe.com.claro.ente.motor.pagos.config.canonical.header.HeaderRequest;
import pe.com.claro.ente.motor.pagos.config.canonical.request.ConsultarConfiguracionRequest;
import pe.com.claro.ente.motor.pagos.config.canonical.request.ValidaPasarelaRequest;
import pe.com.claro.ente.motor.pagos.config.canonical.response.ConsultarConfiguracionResponse;
import pe.com.claro.ente.motor.pagos.config.canonical.response.ValidaPasarelaResponse;
import pe.com.claro.ente.motor.pagos.config.canonical.type.ResponseAuditType;
import pe.com.claro.ente.motor.pagos.config.common.property.PropertiesExternos;
import pe.com.claro.ente.motor.pagos.config.common.util.ClaroUtil;
import pe.com.claro.ente.motor.pagos.config.domain.service.MotorPagosConfiguracionService;

import static org.junit.Assert.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class MotorPagosConfiguracionControllerTest {

    private PropertiesExternos propertiesExternos;

    @Mock
    private MotorPagosConfiguracionService motorPagosConfiguracionService;

    @Mock
    private BindingResult bindingResult;

    @InjectMocks
    private MotorPagosConfiguracionController controller;

    private ValidaPasarelaRequest validaPasarelaRequest;
    
    private ConsultarConfiguracionRequest consultarConfiguracionRequest;

    
    @Before
    public void setUp() throws Exception {
        validaPasarelaRequest = new ValidaPasarelaRequest();
        validaPasarelaRequest.setCodigoPortal("3");
        
        consultarConfiguracionRequest = new ConsultarConfiguracionRequest();
        consultarConfiguracionRequest.setCodigoPasarela("3");
        
        
        propertiesExternos = new PropertiesExternos();
        propertiesExternos.codigoIdf1ValidaPasarela = "IDF1";
        propertiesExternos.mensajeIdf1ValidaPasarela = "Error header: ";
        propertiesExternos.codigoIdf1ConsultarConfiguracion = "IDF1";
        propertiesExternos.mensajeIdf1ConsultarConfiguracion = "Error header: ";
        propertiesExternos.codigoIdt3 = "IDT3";
        propertiesExternos.mensajeIdt3 = "Error técnico: %s";
        // Inyectar manualmente en el controller usando reflexión
        java.lang.reflect.Field field1 = MotorPagosConfiguracionController.class.getDeclaredField("propertiesExternos");
        field1.setAccessible(true);
        field1.set(controller, propertiesExternos);
    }

    @Test
    public void validaPasarelaReturnsSuccessfulResponse() {
        ValidaPasarelaResponse mockResponse = new ValidaPasarelaResponse();
        pe.com.claro.ente.motor.pagos.config.canonical.type.ResponseAuditType audit = new pe.com.claro.ente.motor.pagos.config.canonical.type.ResponseAuditType();
        audit.setIdTransaccion("TXN123");
        audit.setCodigoRespuesta("IDF0");
        audit.setMensajeRespuesta("Validación exitosa");
        mockResponse.setResponseAudit(audit);
        when(motorPagosConfiguracionService.validaPasarela(any(HeaderRequest.class), any(ValidaPasarelaRequest.class)))
                .thenReturn(mockResponse);

        ValidaPasarelaResponse response = controller.validaPasarela(
                "TXN123", "MSGID1", "2025-08-19T12:00:00Z", "user1", "application/json", "web",
                validaPasarelaRequest, bindingResult);

        assertNotNull(response);
        assertNotNull(response.getResponseAudit());
        assertEquals("TXN123", response.getResponseAudit().getIdTransaccion());
        assertEquals("IDF0", response.getResponseAudit().getCodigoRespuesta());
        assertEquals("Validación exitosa", response.getResponseAudit().getMensajeRespuesta());
    }
    

    @Test
    public void validaPasarelaHandlesServiceException() {
        when(motorPagosConfiguracionService.validaPasarela(any(HeaderRequest.class), any(ValidaPasarelaRequest.class)))
                .thenThrow(new RuntimeException("Error inesperado"));

        ValidaPasarelaResponse response = controller.validaPasarela(
                "TXN123", "MSGID1", "2025-08-19T12:00:00Z", "user1", "application/json", "web",
                validaPasarelaRequest, bindingResult);

        assertNotNull(response);
        assertNotNull(response.getResponseAudit());
        assertEquals(propertiesExternos.codigoIdt3, response.getResponseAudit().getCodigoRespuesta());
        assertTrue(response.getResponseAudit().getMensajeRespuesta().contains("Error inesperado"));
    }
    
    @Test
    public void consultarConfiguracionReturnsSuccessfulResponse() {
    	ConsultarConfiguracionResponse mockResponse = new ConsultarConfiguracionResponse();
        pe.com.claro.ente.motor.pagos.config.canonical.type.ResponseAuditType audit = new pe.com.claro.ente.motor.pagos.config.canonical.type.ResponseAuditType();
        audit.setIdTransaccion("TXN123");
        audit.setCodigoRespuesta("IDF0");
        audit.setMensajeRespuesta("Validación exitosa");
        mockResponse.setResponseAudit(audit);
        when(motorPagosConfiguracionService.consultarConfiguracion(any(HeaderRequest.class), any(ConsultarConfiguracionRequest.class)))
                .thenReturn(mockResponse);

        ConsultarConfiguracionResponse response = controller.consultarConfiguracion(
                "TXN123", "MSGID1", "2025-08-19T12:00:00Z", "user1", "application/json", "web",
                consultarConfiguracionRequest, bindingResult);

        assertNotNull(response);
        assertNotNull(response.getResponseAudit());
        assertEquals("TXN123", response.getResponseAudit().getIdTransaccion());
        assertEquals("IDF0", response.getResponseAudit().getCodigoRespuesta());
        assertEquals("Validación exitosa", response.getResponseAudit().getMensajeRespuesta());
    }
    
    @Test
    public void consultarConfiguracionServiceException() {
        when(motorPagosConfiguracionService.consultarConfiguracion(any(HeaderRequest.class), any(ConsultarConfiguracionRequest.class)))
                .thenThrow(new RuntimeException("Error inesperado"));

        ConsultarConfiguracionResponse response = controller.consultarConfiguracion(
                "TXN123", "MSGID1", "2025-08-19T12:00:00Z", "user1", "application/json", "web",
                consultarConfiguracionRequest, bindingResult);

        assertNotNull(response);
        assertNotNull(response.getResponseAudit());
        assertEquals(propertiesExternos.codigoIdt3, response.getResponseAudit().getCodigoRespuesta());
        assertTrue(response.getResponseAudit().getMensajeRespuesta().contains("Error inesperado"));
    }
    
    
}
