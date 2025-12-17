package tn.esprit.araartasnim_4twin5.entites;

import lombok.*;
import lombok.experimental.FieldDefaults;
import tn.esprit.araartasnim_4twin5.entites.Enum.Skills;
import jakarta.persistence.*;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AISystems {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long aiSystemId;

    private String type;
    private boolean available;

    @ElementCollection(targetClass = Skills.class)
    @Enumerated(EnumType.STRING)
    private Set<Skills> skills;


    @OneToMany(mappedBy = "assignedAISystem")
    private List<Calls> calls;


}
