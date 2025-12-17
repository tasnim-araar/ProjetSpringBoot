package tn.esprit.araartasnim_4twin5.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.araartasnim_4twin5.entites.AISystems;
import tn.esprit.araartasnim_4twin5.entites.Agents;
import tn.esprit.araartasnim_4twin5.entites.Calls;
import tn.esprit.araartasnim_4twin5.entites.Enum.CallStatus;
import tn.esprit.araartasnim_4twin5.entites.Enum.Skills;
import tn.esprit.araartasnim_4twin5.repositories.IAISystemsRepository;
import tn.esprit.araartasnim_4twin5.repositories.IAgentsRepository;
import tn.esprit.araartasnim_4twin5.repositories.ICallsRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class CallsServiceImpl implements ICallsServices {

    private final ICallsRepository callsRepository;
    private final IAgentsRepository agentsRepository;
    private final IAISystemsRepository aiSystemsRepository;

    @Override
    public Calls addCalls(Calls calls) {
        calls.setCallsDateTime(LocalDateTime.now());
        calls.setStatus(CallStatus.ON_HOLD);
        return callsRepository.save(calls);
    }

    @Override
    public Calls updateCalls(Calls calls) {
        return callsRepository.save(calls);
    }

    @Override
    public void deleteCalls(Calls calls) {
        callsRepository.delete(calls);
    }

    @Override
    public List<Calls> findCalls(Calls calls) {
        return (List<Calls>) callsRepository.findAll();
    }

    @Override
    public Calls findCallsById(int id) {
        return callsRepository.findById((long) id).orElse(null);
    }

    @Override
    public Calls findCallsById(Long id) {
        return callsRepository.findById(id).orElse(null);
    }

    @Override
    public Calls findById(Long id) {
        return callsRepository.findById(id).orElse(null);
    }

    @Override
    public Calls assignToAgent(Long callsId, Long agentId) {
        Calls calls = findById(callsId);
        Agents agent = agentsRepository.findById(agentId).orElse(null);
        calls.setAssignedAgent(agent);
        return callsRepository.save(calls);
    }

    @Override
    public Calls assignToAgent(Calls calls, Long agentId) {
        Agents agent = agentsRepository.findById(agentId).orElse(null);
        calls.setAssignedAgent(agent);
        return callsRepository.save(calls);
    }

    @Override
    public Calls assignAISystemToCall(Calls c) {
        AISystems aiSystem = c.getAssignedAISystem();
        return c;
    }


    @Override
    public boolean callRequiresHumanAgent(Calls call) {
        Set<Skills> skills = call.getRequiredSkills();
        return skills.contains(Skills.TECHNICAL_SUPPORT);
    }


    @Override
    public void autoAssignCallsToAgents(Set<Long> callIds) {

        for (Long callId : callIds) {

            Calls call = callsRepository.findById(callId).orElse(null);
            if (call == null) continue;

            // 1️⃣ Vérifier si l’appel a besoin d’un agent
            if (!callRequiresHumanAgent(call)) {
                continue; // géré par IA → ignorer
            }

            // 2️⃣ Trouver un agent disponible ET compétent
            Agents agent = agentsRepository
                    .findFirstByAvailableTrueAndSkillsIn(call.getRequiredSkills())
                    .orElse(null);

            if (agent == null) continue;

            // 3️⃣ Affecter l’agent à l’appel
            call.setAssignedAgent(agent);
            call.setStatus(CallStatus.IN_PROGRESS);

            // 4️⃣ Sauvegarde
            callsRepository.save(call);
        }
    }


    @Override
    public void assignCallsToAgents(Set<Long> callsIds) {

        for (Long callId : callsIds) {

            Calls call = callsRepository.findById(callId).orElse(null);
            if (call == null) continue;

            // 1️⃣ Vérifier si intervention humaine requise
            if (!callRequiresHumanAgent(call)) {
                // Appel géré par IA → n'affecter aucun agent
                continue;
            }

            // 2️⃣ Sélection d’un agent disponible et compétent
            Agents agent = agentsRepository
                    .findFirstByAvailableTrueAndSkillsIn(call.getRequiredSkills())
                    .orElse(null);

            if (agent == null) {
                // Aucun agent compétent disponible → ne pas assigner
                continue;
            }

            // 3️⃣ Affectation
            call.setAssignedAgent(agent);
            call.setStatus(CallStatus.IN_PROGRESS);

            // 4️⃣ Mise à jour agent
            agent.setAvailable(false);
            agentsRepository.save(agent);

            // 5️⃣ Sauvegarde appel
            callsRepository.save(call);
        }
    }

}
