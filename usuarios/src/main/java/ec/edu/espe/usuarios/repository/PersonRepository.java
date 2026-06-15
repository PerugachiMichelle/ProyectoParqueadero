package ec.edu.espe.usuarios.repository;

import ec.edu.espe.usuarios.entity.Person;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PersonRepository extends JpaRepository<Person, UUID> {
    boolean existsByEmail (String email);
    boolean existsByDni(String dni);
}
