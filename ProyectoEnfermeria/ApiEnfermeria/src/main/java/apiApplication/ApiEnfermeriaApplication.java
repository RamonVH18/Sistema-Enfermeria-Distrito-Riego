package apiApplication;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 *
 * @author Rodrigo Tovar Vidal
 * @author Leonardo Flores Leyva
 * @author Ramón Valencia Hernández
 * @author Isaac Eduardo Guerrero Ayón
 */
@SpringBootApplication(
        scanBasePackages = {
            "controllers",
            "interfaces",
            "servicios",
            "repositorios",
            "exceptions"
        })
@EnableJpaRepositories(basePackages = "repositorios")
@EntityScan(basePackages = "entidades")
public class ApiEnfermeriaApplication {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(ApiEnfermeriaApplication.class, args);
    }
}