package co.boleteriacentral.boleteria_api.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(info = @Info(
        title = "Boletería Central API",
        version = "1.0",
        description = "Cartelera de eventos y venta de boletas"))
public class OpenApiConfig {
}
