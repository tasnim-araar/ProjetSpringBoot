package tn.esprit.araartasnim_4twin5.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.esprit.araartasnim_4twin5.entites.AISystems;
import tn.esprit.araartasnim_4twin5.repositories.IAISystemsRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service

@Slf4j
@RequiredArgsConstructor
public class AIsystemsServicesimpl implements IAIsystemsServices {

    private final IAISystemsRepository aisystemsRepository;

    @Override
    public AISystems addAISystems(AISystems aiSystem) {
        aiSystem.setAvailable(true);
        return aisystemsRepository.save(aiSystem);
    }

    @Override
    public AISystems findById(Long id) {
        return aisystemsRepository.findById(id).orElse(null);
    }

    @Override
    public AISystems updateAISystems(AISystems aiSystem) {
        return aisystemsRepository.save(aiSystem);
    }

    @Override
    public void deleteAISystems(AISystems aiSystem) {
        aisystemsRepository.delete(aiSystem);
    }

    @Override
    public List<AISystems> findAll() {
        return (List<AISystems>) aisystemsRepository.findAll();
    }

    // Cron job exécuté toutes les 10 secondes
    @Scheduled(cron = "*/5 * * * * *")
    public void cleanOldAISystems() {
        log.info("Cron en cours d'exécution toutes les 10 secondes");

        try {
            List<AISystems> all = (List<AISystems>) aisystemsRepository.findAll();

            if (all.isEmpty()) {
                log.warn("Liste vide ! Aucun système dans la base.");
            } else {
                log.info("Nombre de systèmes dans la base : {}", all.size());
            }

            // Exemple d'erreur volontaire pour tester les logs
            try {
                int x = 10 / 0;
            } catch (ArithmeticException e) {
                log.error("Une erreur est survenue dans le cron : {}", e.getMessage());
            }

        } catch (Exception e) {
            log.error("Erreur inattendue lors de l'accès à la base : {}", e.getMessage(), e);
        }

        log.info("Fin du cron à : {}", LocalDateTime.now());
    }

}
