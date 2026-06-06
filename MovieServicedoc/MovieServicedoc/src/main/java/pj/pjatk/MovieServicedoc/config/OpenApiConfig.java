package pl.pjatk.rentalservice.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.tags.Tag;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI rentalServiceOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Rental Service API")
                        .description("""
                                # API do zarządzania wypożyczeniami filmów
                                
                                ## Funkcjonalności:
                                * Wypożyczanie filmów
                                * Zwracanie filmów
                                * Sprawdzanie wypożyczeń użytkownika
                                * Lista aktywnych wypożyczeń
                                
                                ## Integracja z MovieService:
                                RentalService komunikuje się z MovieService w celu:
                                * Sprawdzenia dostępności kopii
                                * Aktualizacji liczby dostępnych kopii przy wypożyczeniu/zwrocie
                                """)
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Zespół RentalService")
                                .email("rentalservice@example.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8081")
                                .description("Local Server")))
                .tags(List.of(
                        new Tag().name("Rentals").description("Operacje wypożyczeń"),
                        new Tag().name("Returns").description("Operacje zwrotów")));
    }
}