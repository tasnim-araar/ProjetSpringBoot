package tn.esprit.araartasnim_4twin5.services;

import tn.esprit.araartasnim_4twin5.entites.ProjectsDetails;
import java.util.List;

public interface IProjectsDetailsServices {

    ProjectsDetails addProjectDetails(ProjectsDetails projectDetails);

    ProjectsDetails findById(Long id);

    ProjectsDetails updateProjectDetails(ProjectsDetails projectDetails);

    void deleteProjectDetails(ProjectsDetails projectDetails);

    List<ProjectsDetails> findAll();
}
