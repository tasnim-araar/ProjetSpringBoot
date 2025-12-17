package tn.esprit.araartasnim_4twin5.Controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.araartasnim_4twin5.entites.AISystems;
import tn.esprit.araartasnim_4twin5.services.IAIsystemsServices;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("aisystems")
public class AISystemsRestController {

    private final IAIsystemsServices aisystemsServices;
    @PostMapping("add")
    public AISystems addAISystem(@RequestBody AISystems aiSystem) {
        return aisystemsServices.addAISystems(aiSystem);}
    @PutMapping("update")
    public AISystems updateAISystem(@RequestBody AISystems aiSystem) {
        return aisystemsServices.updateAISystems(aiSystem);}
    @DeleteMapping("delete")
    public void deleteAISystem(@RequestBody AISystems aiSystem) {
        aisystemsServices.deleteAISystems(aiSystem);}
    @GetMapping("get/{id}")
    public AISystems getAISystemById(@PathVariable Long id) {
        return aisystemsServices.findById(id);}
    @GetMapping("all")
    public List<AISystems> getAllAISystems() {
        return aisystemsServices.findAll();
    }
}
