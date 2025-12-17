package tn.esprit.araartasnim_4twin5.entites;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Projects {

    @Setter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long projectId;

    private String libelle;
    private LocalDate startDate;
    private LocalDate endDate;


    @ManyToMany

    Set<Agents> agents= new HashSet<>();


    @OneToOne(cascade ={CascadeType.PERSIST,CascadeType.REMOVE})
    private ProjectsDetails details;


}
