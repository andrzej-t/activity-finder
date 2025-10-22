package com.myapp.backendactivityfinder.facade;

import com.myapp.backendactivityfinder.domain.Activity;
import com.myapp.backendactivityfinder.domain.ActivityDto;
import com.myapp.backendactivityfinder.mapper.ActivityMapper;
import com.myapp.backendactivityfinder.service.ActivityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
@RequiredArgsConstructor
public class ActivityFacade {

    private final ActivityService activityService;
    private final ActivityMapper activityMapper;

    public List<ActivityDto> showActivities() {
        List<Activity> activityList = activityService.getAllActivities();
        return activityMapper.mapToActivityDtoList(activityList);
    }

    public List<Activity> showNewestAct() { return activityService.getNewestAct(); }

    public List<Activity> showRandomAct() { return activityService.getRandomAct(); }

    public List<Activity> showNameAct() { return activityService.getNameAct(); }

    public List<Activity> showMinTimeAct() { return activityService.getMinTimeAct(); }

    public List<Activity> showMaxTimeAct() { return activityService.getMaxTimeAct(); }

    public List<ActivityDto> showFilteredActivities(List<String> filterNames) {
        List<Activity> filteredActivities = activityService.filterActivities(filterNames);
        return activityMapper.mapToActivityDtoList(filteredActivities);
    }
}
