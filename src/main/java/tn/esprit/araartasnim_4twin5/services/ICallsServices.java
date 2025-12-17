package tn.esprit.araartasnim_4twin5.services;

import tn.esprit.araartasnim_4twin5.entites.Calls;

import java.util.List;
import java.util.Set;

public interface ICallsServices {

    Calls addCalls(Calls calls);
    Calls updateCalls(Calls calls);
    void deleteCalls(Calls calls);
    List<Calls> findCalls(Calls calls);
    Calls findCallsById(int id);
    Calls findCallsById(Long id);
    Calls findById(Long id);

    Calls assignToAgent(Long callsId, Long agentId);
    Calls assignToAgent(Calls calls, Long agentId);

    Calls assignAISystemToCall(Calls c);


    void autoAssignCallsToAgents(Set<Long> callIds);
    boolean callRequiresHumanAgent(Calls call);
    void assignCallsToAgents(Set<Long> callsIds);

}
