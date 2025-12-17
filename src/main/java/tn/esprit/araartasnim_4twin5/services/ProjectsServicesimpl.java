package tn.esprit.araartasnim_4twin5.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.araartasnim_4twin5.entites.Agents;
import tn.esprit.araartasnim_4twin5.entites.Enum.Skills;
import tn.esprit.araartasnim_4twin5.entites.Projects;
import tn.esprit.araartasnim_4twin5.repositories.IAgentsRepository;
import tn.esprit.araartasnim_4twin5.repositories.IProjectsRepository;

import java.time.LocalDate;
import java.util.List;


@Service
@RequiredArgsConstructor
public class ProjectsServicesimpl implements IProjectsServices {

    private final IProjectsRepository projectsRepository;
    private final IAgentsRepository agentsRepository;
    @Override
    public Projects addProject(Projects project) {
        return projectsRepository.save(project);
    }
    @Override
    public Projects findById(Long id) {
        return projectsRepository.findById(id).orElse(null);
    }
    @Override
    public Projects updateProject(Projects project) {
        return projectsRepository.save(project);
    }
    @Override
    public void deleteProject(Projects project) {
        projectsRepository.delete(project);
    }
    @Override
    public List<Projects> findAll() {
        List<Projects> list = new java.util.ArrayList<>();
        projectsRepository.findAll().forEach(list::add);
        return list;
    }

    public Projects assignAgentToProject(Projects project, Long id ) {
        Agents agent =agentsRepository.findById(id).orElse(null);
        project.getAgents().add(agent);
        projectsRepository.save(project);
        return null;
    }

    @Override
    public List<Projects> findByEndDateBefore(LocalDate date) {
        return projectsRepository.findByEndDateBefore(date);
    }

    @Override
    public List<Projects> getExpiredProjects() {
        return List.of();
    }


    @Override
    public List<Projects> getProjectsByCritera(LocalDate date1, LocalDate date2)
    {
        return projectsRepository.findByStartDateGreaterThanEqualAndEndDateLessThanEqual(date1,date2);
    }


    @Override
    public List<Projects> getProjectsByClient(String nomClient) {
        return projectsRepository.findByDetails_Client(nomClient);
    }
}
