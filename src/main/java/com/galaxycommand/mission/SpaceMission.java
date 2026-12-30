package com.galaxycommand.mission;

import com.galaxycommand.planet.Planet;
import com.galaxycommand.ship.Ship;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@Getter
@Setter
@Table(name = "space_mission")
public class SpaceMission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private long id;
    @NotBlank
    private String name;
    @NotBlank
    private String description;
    @NotNull
    @Enumerated(EnumType.STRING)
    private Status status=Status.PLANNED;
    @Positive
    @Setter(AccessLevel.NONE)
    private int dificulty;
    @PositiveOrZero
    private double fuelCost;
    @PositiveOrZero
    @Setter(AccessLevel.NONE)
    private double successProbability;
    @ManyToOne
    @JoinColumn(name = "ship_id", nullable = false)
    private Ship ship;
    @ManyToOne
    @JoinColumn(name = "planet_id", nullable = false)
    private Planet destinationPlanet;

    public SpaceMission(String name, String description, int dificulty,
        double fuelCost, Ship ship, Planet destinationPlanet){
        if(fuelCost <= 0 || dificulty<1 || dificulty > 10){
            throw new IllegalArgumentException("Invalid fuel cost or dificulty values");
        }

        this.name = name;
        this.description = description;
        this.dificulty = dificulty;
        this.fuelCost = fuelCost;
        this.ship = ship;
        this.destinationPlanet = destinationPlanet;
    }
}
