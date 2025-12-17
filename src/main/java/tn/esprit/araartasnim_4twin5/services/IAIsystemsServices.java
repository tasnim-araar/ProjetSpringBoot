package tn.esprit.araartasnim_4twin5.services;

import tn.esprit.araartasnim_4twin5.entites.AISystems;
import java.util.List;

public interface IAIsystemsServices {

    AISystems addAISystems(AISystems aiSystem);

    AISystems findById(Long id);

    AISystems updateAISystems(AISystems aiSystem);

    void deleteAISystems(AISystems aiSystem);

    List<AISystems> findAll();
}
