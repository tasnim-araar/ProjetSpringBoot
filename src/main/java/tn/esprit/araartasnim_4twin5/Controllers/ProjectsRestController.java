package tn.esprit.araartasnim_4twin5.Controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.araartasnim_4twin5.entites.Projects;
import tn.esprit.araartasnim_4twin5.services.IProjectsServices;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("projects")
public class ProjectsRestController {

    private final IProjectsServices projectsServices;
    @PostMapping("add")
    public Projects addProject(@RequestBody Projects project) {
        return projectsServices.addProject(project);}
    @PutMapping("update")
    public Projects updateProject(@RequestBody Projects project) {
        return projectsServices.updateProject(project);}
    @DeleteMapping("delete")
    public void deleteProject(@RequestBody Projects project) {
        projectsServices.deleteProject(project);}
    @GetMapping("get/{id}")
    public Projects getProjectById(@PathVariable Long id) {
        return projectsServices.findById(id);}
    @GetMapping("all")
    public List<Projects> getAllProjects() {
        return projectsServices.findAll();
    }

    @PostMapping("assignToProject/{agentId}")
    public Projects assignToAgent(@RequestBody Projects project, @PathVariable Long agentId) {
        return projectsServices.assignAgentToProject(project, agentId);

    }

    @GetMapping("expiredProjects")
    public List<Projects> getExpiredProjects()
    {
        return projectsServices.getExpiredProjects();
    }

    @GetMapping("getProjectByCritera")
    List<Projects> getProjectsByCritera(LocalDate date1, LocalDate date2)
    {
        return projectsServices.getProjectsByCritera(date1, date2);
    }
}
