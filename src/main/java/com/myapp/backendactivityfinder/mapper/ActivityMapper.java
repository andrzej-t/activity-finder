package com.myapp.backendactivityfinder.mapper;

import com.myapp.backendactivityfinder.domain.Activity;
import com.myapp.backendactivityfinder.domain.ActivityDto;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class ActivityMapper {

    public ActivityDto mapToActivityDto(final Activity activity) {
        return new ActivityDto(
                activity.getId(),
                activity.getName(),
                activity.getDescription(),
                activity.getOnePerson(),
                activity.getTwoPeople(),
                activity.getMorePeople(),
                activity.getArt(),
                activity.getEducational(),
                activity.getMotion(),
                activity.getOutdoor(),
                activity.getIndoor(),
                activity.getInCar(),
                activity.getSummer(),
                activity.getWinter(),
                activity.getMinTime(),
                activity.getMaxTime()
        );
    }

    public List<ActivityDto> mapToActivityDtoList(final List<Activity> activityList) {
        return  activityList.stream()
                .map(this::mapToActivityDto)
                .collect(Collectors.toList());
    }
}
