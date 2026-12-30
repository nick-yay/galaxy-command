package com.galaxycommand.planet;

import java.util.ArrayList;
import com.galaxycommand.mission.SpaceMission;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.List;

@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "planet")
public class Planet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;
    @NotBlank
    private String name;
    @NotBlank
    private String region;
    @Setter(AccessLevel.NONE)
    @Positive
    private int riskLevel;
    @OneToMany(mappedBy = "planet")
    @Setter(AccessLevel.NONE)
    private List<SpaceMission> missions = new ArrayList<>();

    public Planet(String name, String region, int riskLevel){
        if (riskLevel<1 || riskLevel>10){
            throw new IllegalArgumentException("Risk level must be between 1 and 10");
        }
        this.name = name;
        this.region = region;
        this.riskLevel = riskLevel;
    }

    public void addMissionReference(SpaceMission spaceMission){
        if(!missions.contains(spaceMission)){
            missions.add(spaceMission);
        }
    }
}
