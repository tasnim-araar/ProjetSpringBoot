package tn.esprit.araartasnim_4twin5.Controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.araartasnim_4twin5.entites.Agents;
import tn.esprit.araartasnim_4twin5.entites.Enum.Skills;
import tn.esprit.araartasnim_4twin5.services.IAgentsServices;
import tn.esprit.araartasnim_4twin5.services.ICallsServices;

import java.util.List;
import java.util.Set;

@RestController
@RequiredArgsConstructor
@RequestMapping("agents")
public class AgentsRestController {

    private final IAgentsServices agentsServices;
    private final ICallsServices callsService;
    @PostMapping("add")
    public Agents addAgent(@RequestBody Agents agent) {
        return agentsServices.addAgents(agent);}
    @PutMapping("update")
    public Agents updateAgent(@RequestBody Agents agent) {
        return agentsServices.updateAgents(agent);}
    @DeleteMapping("delete")
    public void deleteAgent(@RequestBody Agents agent) {
        agentsServices.deleteAgents(agent);}
    @GetMapping("get/{id}")
    public Agents getAgentById(@PathVariable Long id) {
        return agentsServices.findById(id);}
    @GetMapping("all")
    public List<Agents> getAllAgents() {
        return agentsServices.findAll();
    }

    @GetMapping("available")
    public List<Agents> getAvailableAgents() {
        return agentsServices.getAvailableAgents();
    }

    @GetMapping("skill/{skill}")
    public List<Agents> getAgentsBySkill(@PathVariable Skills skill) {
        return agentsServices.getAgentsBySkill(skill);
    }

    @GetMapping("available_for_call")
    public List<Agents> getAvailableAgentsForCall(@RequestParam Set<Skills> skills) {
        return agentsServices.getAgentsBySkillsIn(skills);
    }

    @PostMapping("/autoAssign")
    public String autoAssignCalls(@RequestBody Set<Long> callIds) {
        callsService.autoAssignCallsToAgents(callIds);
        return "Appels assignés automatiquement aux agents compétents !";
    }
}
