package tn.esprit.araartasnim_4twin5.services;

import tn.esprit.araartasnim_4twin5.entites.Agents;
import tn.esprit.araartasnim_4twin5.entites.Enum.Skills;

import java.util.List;
import java.util.Set;

public interface IAgentsServices {
    Agents addAgents(Agents agent);
    Agents updateAgents(Agents agent);
    void deleteAgents(Agents agent);
    Agents findById(Long id);
    List<Agents> findAll();
    List<Agents> getAvailableAgents();
    List<Agents> getAgentsBySkill(Skills skill);
    List<Agents> getAgentsBySkillsIn(Set<Skills> skills);

}
