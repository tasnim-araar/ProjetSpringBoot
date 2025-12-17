package tn.esprit.araartasnim_4twin5.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.araartasnim_4twin5.entites.Agents;
import tn.esprit.araartasnim_4twin5.entites.Enum.Skills;
import tn.esprit.araartasnim_4twin5.repositories.IAgentsRepository;
import java.util.List;
import java.util.Set;


@Service
@RequiredArgsConstructor
public class AgentsServicesimpl implements IAgentsServices {

    private final IAgentsRepository agentsrepository;
    public Agents addAgents(Agents agent) {
        agent.setAvailable(true);
        return agentsrepository.save(agent);
    }
    public Agents findById(Long id) {
        return agentsrepository.findById(id).orElse(null);
    }
    public Agents updateAgents(Agents agent) {
        return agentsrepository.save(agent);
    }
    public void deleteAgents(Agents agent) {
        agentsrepository.delete(agent);
    }

    public List<Agents> findAll() {
        List<Agents> list = new java.util.ArrayList<>();
        agentsrepository.findAll().forEach(list::add);
        return list;
    }

    @Override
    public List<Agents> getAvailableAgents()
    {
        return agentsrepository.findByAvailableTrue();
    }

    @Override
    public List<Agents> getAgentsBySkill(Skills skill)
    {
        return agentsrepository.findBySkillsContains(skill);
    }

    @Override
    public List<Agents> getAgentsBySkillsIn(Set<Skills> skills)
    {
        return agentsrepository.findByAvailableTrueAndSkillsIn(skills);
    }


}
