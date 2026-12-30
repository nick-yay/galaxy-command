package com.galaxycommand.ship;

import java.util.ArrayList;
import com.galaxycommand.mission.SpaceMission;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.List;

@NoArgsConstructor
@Getter
@Setter
@Table(name = "ship")
@Entity
public class Ship {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private long id;
    @NotBlank
    private String name;
    @Enumerated(EnumType.STRING)
    @NotNull
    private ShipClass shipClass;
    @PositiveOrZero
    @Setter(AccessLevel.NONE)
    private double currentFuel;
    @Positive
    private double fuelCapacity;
    @Positive
    private int crewCapacity;
    @Setter(AccessLevel.NONE)
    @OneToMany(mappedBy = "ship")
    private List<SpaceMission> missions = new ArrayList<>();

    public Ship(String name, ShipClass shipClass, double currentFuel, double fuelCapacity,
        int crewCapacity) {
        if (currentFuel < 0 || fuelCapacity <= 0
        || currentFuel > fuelCapacity || crewCapacity <= 0) {
    throw new IllegalArgumentException("Invalid ship capacity or fuel values");
}
        this.name = name;
        this.shipClass = shipClass;
        this.currentFuel = currentFuel;
        this.fuelCapacity = fuelCapacity;
        this.crewCapacity = crewCapacity;
    }

    public void fillUp(double fuel){
        if(fuel<=0){
            throw new IllegalArgumentException("Fuel must be greater than zero");
        }
        if(fuelCapacity<(fuel+currentFuel)){
            throw new IllegalArgumentException("Current fuel cannot be greater than the fuel capacity");
        }

        currentFuel+=fuel;
    }

    public void consumeFuel(double fuel){
        if(fuel<=0){
            throw new IllegalArgumentException("Invalid fuel value");
        }
        currentFuel-=fuel;
    }

    public void addMissionReference(SpaceMission spaceMission){
        if(!missions.contains(spaceMission)){
            missions.add(spaceMission);
        }
    }
}
