
package krushi_hub.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import krushi_hub.entity.Farmer;

@Repository
public interface FarmerRepository extends JpaRepository<Farmer, Long> {

    boolean existsByEmail(String email);

    Optional<Farmer> findByEmail(String email);

    Optional<Farmer> findByMobile(String mobile);

}
