package com.myapp.backendactivityfinder.controller;

import com.myapp.backendactivityfinder.domain.Activity;
import com.myapp.backendactivityfinder.domain.ActivityDto;
import com.myapp.backendactivityfinder.facade.ActivityFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/v1")
@RequiredArgsConstructor
public class ActivityController {

    private final ActivityFacade activityFacade;

    @GetMapping(value = "/activities")
    public List<ActivityDto> getActivities() { return activityFacade.showActivities(); }

    @GetMapping(value = "/random")
    public List<Activity> getRandomActivities() { return activityFacade.showRandomAct(); }

    @GetMapping(value = "/name")
    public List<Activity> getNameActivities() { return activityFacade.showNameAct(); }

    @GetMapping(value = "/min")
    public List<Activity> getMinTimeActivities() {
        return activityFacade.showMinTimeAct();
    }

    @GetMapping(value = "/max")
    public List<Activity> getMaxTimeActivities() { return activityFacade.showMaxTimeAct(); }

    @GetMapping(value = "/activities/filtered")
    public List<ActivityDto> getFilteredActivities(@RequestParam(required = false) List<String> filters) {
        return activityFacade.showFilteredActivities(filters);
    }
    @GetMapping(value = "/newest")
    public List<Activity> getNewestActivities() { return activityFacade.showNewestAct(); }
}
