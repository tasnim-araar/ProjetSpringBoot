package tn.esprit.araartasnim_4twin5.repositories;


import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import tn.esprit.araartasnim_4twin5.entites.Calls;
import tn.esprit.araartasnim_4twin5.entites.Enum.Skills;

import java.util.List;

public interface ICallsRepository extends CrudRepository<Calls, Long> {

}
