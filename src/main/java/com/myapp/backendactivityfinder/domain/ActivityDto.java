package com.myapp.backendactivityfinder.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;


@Data
@Builder
@AllArgsConstructor
public class ActivityDto {
    private Long id;
    private String name;
    private String description;
    private Boolean onePerson;
    private Boolean twoPeople;
    private Boolean morePeople;
    private Boolean art;
    private Boolean educational;
    private Boolean motion;
    private Boolean outdoor;
    private Boolean indoor;
    private Boolean inCar;
    private Boolean summer;
    private Boolean winter;
    private Integer minTime;
    private Integer maxTime;
}
