package dz.garage.utilisateurs.infrastructure;

import dz.garage.utilisateurs.domain.Role;
import dz.garage.utilisateurs.domain.Utilisateur;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/** Crée un compte garagiste de test, uniquement en développement. */
@Component
@Profile("dev")
public class DonneesDeTest implements CommandLineRunner {

    private final UtilisateurRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JdbcTemplate jdbc;

    public DonneesDeTest(UtilisateurRepository repository, PasswordEncoder passwordEncoder, JdbcTemplate jdbc) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.jdbc = jdbc;
    }

    @Override
    public void run(String... args) {
        if (repository.findByEmailIgnoreCase("admin@garage.dz").isPresent()) {
            return;
        }
        Long garageId = jdbc.queryForObject(
                "INSERT INTO garage (nom) VALUES ('Garage de test') RETURNING id", Long.class);
        repository.save(new Utilisateur(garageId, "Garagiste de test", "admin@garage.dz",
                passwordEncoder.encode("garage123"), Role.ADMIN));
    }
}
