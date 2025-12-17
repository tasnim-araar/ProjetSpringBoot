package tn.esprit.araartasnim_4twin5.repositories;


import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import tn.esprit.araartasnim_4twin5.entites.AISystems;

import java.util.Optional;

public interface IAISystemsRepository extends CrudRepository<AISystems, Long> {

    @Query("SELECT a FROM AISystems a WHERE a.aiSystemId = :aiSystemId AND a.available = true AND size(a.calls) < 2")
    Optional<AISystems> findAvailableAISystemById(Long aiSystemId);
}
