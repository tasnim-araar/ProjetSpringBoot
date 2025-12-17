package tn.esprit.araartasnim_4twin5.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.araartasnim_4twin5.entites.ProjectsDetails;
import tn.esprit.araartasnim_4twin5.repositories.IProjecsDetailsRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectsDetailsServicesImpl implements IProjectsDetailsServices {
    private final IProjecsDetailsRepository projectsDetailsRepository;
    @Override
    public ProjectsDetails addProjectDetails(ProjectsDetails projectDetails) {
        return projectsDetailsRepository.save(projectDetails);
    }
    @Override
    public ProjectsDetails findById(Long id) {
        return projectsDetailsRepository.findById(id).orElse(null);}
    @Override
    public ProjectsDetails updateProjectDetails(ProjectsDetails projectDetails) {
        return projectsDetailsRepository.save(projectDetails);}
    @Override
    public void deleteProjectDetails(ProjectsDetails projectDetails) {
        projectsDetailsRepository.delete(projectDetails);}
    @Override
    public List<ProjectsDetails> findAll() {
        List<ProjectsDetails> list = new ArrayList<>();
        projectsDetailsRepository.findAll().forEach(list::add);
        return list;
    }
}
