package tn.esprit.araartasnim_4twin5.repositories;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import tn.esprit.araartasnim_4twin5.entites.Enum.Skills;
import tn.esprit.araartasnim_4twin5.entites.Projects;

import java.time.LocalDate;
import java.util.Collection;
import java.util.Date;
import java.util.List;

public interface IProjectsRepository extends CrudRepository<Projects, Long> {

    List<Projects> findByEndDateBefore(LocalDate date);

    List<Projects> findByStartDateGreaterThanEqualAndEndDateLessThanEqual(
            LocalDate startDate,
            LocalDate endDate
    );
    List <Projects> findByDetails_Client( String nomClient);
    @Query("select p from Projects p where p.details.client = :nomClient")
    List<Projects> getProjectsByClient(@Param("nomClient") String nomClient);

    @Query("select p from Projects p join p.agents a where a.name = :nomAgent")
    List<Projects> findProjectsByAgents(@Param("nomAgent") String nomAgent);


}



