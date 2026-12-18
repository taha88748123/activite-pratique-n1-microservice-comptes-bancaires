package ma.enset.sd.banque.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI banqueOpenAPI() {
        return new OpenAPI().info(new Info()
                .title("Microservice Comptes Bancaires")
                .description("API REST / Spring Data REST / GraphQL de gestion des comptes bancaires - Activite Pratique N1 (Systemes Distribues)")
                .version("1.0.0")
                .contact(new Contact().name("ENSET - Systemes Distribues").email("contact@enset.ma"))
                .license(new License().name("MIT")));
    }
}
