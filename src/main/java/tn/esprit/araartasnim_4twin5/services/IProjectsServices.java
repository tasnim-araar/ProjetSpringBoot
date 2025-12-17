package tn.esprit.araartasnim_4twin5.services;

import tn.esprit.araartasnim_4twin5.entites.Agents;
import tn.esprit.araartasnim_4twin5.entites.Projects;

import java.time.LocalDate;
import java.util.List;

public interface IProjectsServices {

    Projects addProject(Projects project);

    Projects findById(Long id);

    Projects updateProject(Projects project);

    void deleteProject(Projects project);

    List<Projects> findAll();
    public Projects assignAgentToProject(Projects project, Long id );
    List<Projects> findByEndDateBefore(LocalDate date);
    List<Projects> getExpiredProjects();
    List<Projects> getProjectsByCritera(LocalDate date1, LocalDate date2);
    List<Projects> getProjectsByClient(String nomClient);
}
