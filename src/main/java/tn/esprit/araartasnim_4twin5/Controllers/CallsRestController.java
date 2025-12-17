package tn.esprit.araartasnim_4twin5.Controllers;

import tn.esprit.araartasnim_4twin5.services.CallsServiceImpl;
import tn.esprit.araartasnim_4twin5.entites.Calls;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequiredArgsConstructor
@RequestMapping("calls")
public class CallsRestController {
    private final CallsServiceImpl callsServices;
    private final CallsServiceImpl callsServiceImpl;

    @PostMapping("addCalls")
    public Calls add(@RequestBody Calls calls) {
        return callsServices.addCalls(calls);
    }
    @PutMapping("update")
    public Calls update(@RequestBody Calls calls) {
        return callsServices.updateCalls(calls);
    }
    @DeleteMapping("delete")
    public void delete(@RequestBody Calls calls) {
        callsServices.deleteCalls(calls);
    }
    @GetMapping("get/{id}")
    public Calls getById(@PathVariable Long id) {
        return callsServices.findCallsById(id);}
    @GetMapping("all")
    public List<Calls> getAll(Calls calls) {
        return callsServices.findCalls(calls);
    }

    public Calls assignToAgent(@PathVariable Long callsId, @PathVariable Long agentId){
        return  callsServices.assignToAgent(callsId, agentId);
    }

    @PostMapping("assignToAgent/{agentId}")
    public Calls assignToAgent(@RequestBody Calls calls, @PathVariable Long agentId){
        return  callsServices.assignToAgent(calls, agentId);
    }

    @PostMapping("assignAi")
    public Calls assignAi(@RequestBody Calls calls){
        return callsServices.assignAISystemToCall(calls);
    }

    // Vérifier si l'appel nécessite un agent humain
    @GetMapping("/requiresHuman/{id}")
    public boolean requiresHuman(@PathVariable Long id) {
        Calls call = callsServiceImpl.findCallsById(id);
        return callsServiceImpl.callRequiresHumanAgent(call);
    }

    @PostMapping("/assign")
    public String assignCalls(@RequestBody Set<Long> callIds) {
        callsServiceImpl.assignCallsToAgents(callIds);
        return "Affectation des appels terminée !";
    }


}

