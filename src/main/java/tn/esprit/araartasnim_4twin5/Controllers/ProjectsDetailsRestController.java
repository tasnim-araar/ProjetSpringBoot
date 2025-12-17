package tn.esprit.araartasnim_4twin5.Controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.araartasnim_4twin5.entites.ProjectsDetails;
import tn.esprit.araartasnim_4twin5.services.IProjectsDetailsServices;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("projectsDetails")
public class ProjectsDetailsRestController {

    private final IProjectsDetailsServices projectsDetailsServices;
    @PostMapping("add")
    public ProjectsDetails addProjectDetails(@RequestBody ProjectsDetails projectDetails) {
        return projectsDetailsServices.addProjectDetails(projectDetails);}
    @PutMapping("update")
    public ProjectsDetails updateProjectDetails(@RequestBody ProjectsDetails projectDetails) {
        return projectsDetailsServices.updateProjectDetails(projectDetails);}
    @DeleteMapping("delete")
    public void deleteProjectDetails(@RequestBody ProjectsDetails projectDetails) {
        projectsDetailsServices.deleteProjectDetails(projectDetails);}
    @GetMapping("get/{id}")
    public ProjectsDetails getProjectDetailsById(@PathVariable Long id) {
        return projectsDetailsServices.findById(id);}
    @GetMapping("all")
    public List<ProjectsDetails> getAllProjectDetails() {
        return projectsDetailsServices.findAll();
    }
}

