package com.myapp.backendactivityfinder.domain;

import lombok.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "activity")
public class Activity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", unique = true)
    private Long id;

    @Column(name = "name", unique = true)
    @NotNull
    private String name;

    @Column(name = "description")
    @NotNull
    private String description;

    @Column(name = "one")
    @NotNull
    private Boolean onePerson;

    @Column(name = "two")
    @NotNull
    private Boolean twoPeople;

    @Column(name = "more")
    @NotNull
    private Boolean morePeople;

    @Column(name = "art")
    @NotNull
    private Boolean art;

    @Column(name = "educational")
    @NotNull
    private Boolean educational;

    @Column(name = "motion")
    @NotNull
    private Boolean motion;

    @Column(name = "outdoor")
    @NotNull
    private Boolean outdoor;

    @Column(name = "indoor")
    @NotNull
    private Boolean indoor;

    @Column(name = "in_car")
    @NotNull
    private Boolean inCar;

    @Column(name = "summer")
    @NotNull
    private Boolean summer;

    @Column(name = "winter")
    @NotNull
    private Boolean winter;

    @Column(name = "min_time")
    @NotNull
    private Integer minTime;

    @Column(name = "max_time")
    @NotNull
    private Integer maxTime;
}
