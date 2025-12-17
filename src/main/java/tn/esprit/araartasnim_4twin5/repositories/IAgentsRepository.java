package tn.esprit.araartasnim_4twin5.repositories;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import tn.esprit.araartasnim_4twin5.entites.Agents;
import tn.esprit.araartasnim_4twin5.entites.Enum.Skills;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface IAgentsRepository extends CrudRepository<Agents, Long> {
    List<Agents> findByAvailableTrue();
    List<Agents> findBySkillsContains(Skills skill);
    List<Agents> findByAvailableTrueAndSkillsIn(Set<Skills> skills);


    // Récupérer un agent disponible par son ID
    Optional<Agents> findByAgentsIdAndAvailableTrue(Long agentId);

    @Query("SELECT a FROM Agents a JOIN a.skills s WHERE a.available = true AND s IN :skills")
    Optional<Agents> findFirstAvailableAgentWithSkill(@Param("skills") Set<Skills> skills);

    Optional<Agents> findFirstByAvailableTrueAndSkillsIn(Set<Skills> skills);

    // Q3 : Agents possédant une compétence donnée
    @Query("SELECT a FROM Agents a WHERE :skill MEMBER OF a.skills")
    List<Agents> findAgentsBySkill(@Param("skill") Skills skill);

    // Q6 : Agents ayant traité plus de 5 appels
    @Query("""
           SELECT a.name, COUNT(c)
           FROM Agents a 
           JOIN a.calls c
           GROUP BY a.name
           HAVING COUNT(c) > 5
           """)
    List<Object[]> findTopActiveAgents();

    // Q4 : Agent le plus compétent et disponible pour un appel donné
    @Query("""
           SELECT a FROM Agents a
           JOIN Calls c ON c.id = :callsId
           WHERE a.available = true
           ORDER BY (
               SELECT COUNT(s) 
               FROM Agents ag 
               JOIN ag.skills s 
               WHERE ag.id = a.id 
               AND s MEMBER OF c.requiredSkills
           ) DESC
           """)
    Agents findMostCompetentAgentForCall(@Param("callsId") Long callsId);
}
