package com.gmpp.maintenance.entity;

import com.gmpp.maintenance.enums.MachineStatus;
import com.gmpp.maintenance.enums.MachineType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "machines")
@Data  //  @Data =  @getter + @Setter + @ToString + @EqualsAndHachCode + @RequiredArgsConstructor
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Machine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String brand;
    private String model;
    private String serialNumber;
    private Integer yearManufactured;
    private LocalDate dateCommissioned;
    private String location;
    private Double operatingHours;


    @Enumerated(EnumType.STRING)
    private MachineType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MachineStatus status;



    //______________________________________ Relations __________________________________________

    @OneToMany(mappedBy = "machine", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<Intervention> interventions = new ArrayList<>();



    @OneToMany(mappedBy = "machine", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<MaintenancePoint> maintenancePoints = new ArrayList<>();


    //______________________________________ Time ______________________________________________

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // change values on creating or updating
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }



    //______________________________________ Helper Methods _______________________________________________

    public void addIntervention(Intervention intervention) {
        interventions.add(intervention);
        intervention.setMachine(this);
    }

    public void removeIntervention(Intervention intervention) {
        interventions.remove(intervention);
        intervention.setMachine(null);
    }

    public void addMaintenancePoint(MaintenancePoint point) {
        maintenancePoints.add(point);
        point.setMachine(this);
    }

    public void removeMaintenancePoint(MaintenancePoint point) {
        maintenancePoints.remove(point);
        point.setMachine(null);
    }
}