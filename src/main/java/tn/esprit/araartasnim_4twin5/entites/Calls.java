package tn.esprit.araartasnim_4twin5.entites;

import lombok.*;
import lombok.experimental.FieldDefaults;
import tn.esprit.araartasnim_4twin5.entites.Enum.CallStatus;
import tn.esprit.araartasnim_4twin5.entites.Enum.Skills;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Calls {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long callsId;

    private LocalDateTime callsDateTime;
    private String phoneNumber;

    @ElementCollection(targetClass = Skills.class)
    @Enumerated(EnumType.STRING)
    private Set<Skills> requiredSkills;

    @Enumerated(EnumType.STRING)
    private CallStatus status;


    @ManyToOne
    @JoinColumn(name = "aiSystem_id")
    private AISystems assignedAISystem;

    // ✅ Relation ManyToOne vers Agent
    @ManyToOne
    @JoinColumn(name = "agent_id")
    private Agents assignedAgent;

    

}
