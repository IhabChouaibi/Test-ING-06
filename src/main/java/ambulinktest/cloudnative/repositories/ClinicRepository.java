package ambulinktest.cloudnative.repositories;


import ambulinktest.cloudnative.entity.Clinic;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClinicRepository extends JpaRepository<Clinic, Long> {

    boolean existsByCode(String code);

    boolean existsByEmail(String email);

    boolean existsByCodeAndIdNot(String code, Long id);

    boolean existsByEmailAndIdNot(String email, Long id);
}