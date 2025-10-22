package com.myapp.backendactivityfinder.service;

import com.myapp.backendactivityfinder.domain.Activity;
import com.myapp.backendactivityfinder.repository.ActivityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class ActivityService {

    private final ActivityRepository repository;

    public void saveActivity(final Activity activity) {
        repository.save(activity);
    }

    public Optional<Activity> findById(Long id) {
        return repository.findById(id);
    }

    public List<Activity> getAllActivities() { return repository.findAll();}

    public List<Activity> getNameAct() { return repository.findByName(null);}

    public List<Activity> getMinTimeAct() { return repository.findByMinTime(null);}

    public List<Activity> getMaxTimeAct() { return repository.findByMaxTime(null);}

    public List<Activity> filterActivities(List<String> filterNames) {
        List<Activity> allActivities = getAllActivities();
        if (filterNames == null || filterNames.isEmpty()) {
            return allActivities;
        }

        return allActivities.stream()
                .filter(activity -> filterNames.stream().allMatch(filterName -> {
                    switch (filterName) {
                        case "onePerson": return activity.getOnePerson();
                        case "twoPeople": return activity.getTwoPeople();
                        case "morePeople": return activity.getMorePeople();
                        case "outdoor": return activity.getOutdoor();
                        case "indoor": return activity.getIndoor();
                        case "summer": return activity.getSummer();
                        case "winter": return activity.getWinter();
                        case "inCar": return activity.getInCar();
                        case "educational": return activity.getEducational();
                        case "art": return activity.getArt();
                        case "motion": return activity.getMotion();
                        default: return true;
                    }
                }))
                .collect(Collectors.toList());
    }

    public List<Activity> getNewestAct() {
        List<Activity> allActivities = repository.findAll();
        int size = allActivities.size();
        if (size <= 5) {
            return allActivities;
        } else {
            return allActivities.subList(size - 5, size);
        }
    }

    public List<Activity> getRandomAct() {
        Random random = new Random();
        List<Activity> allActivities = getAllActivities();
        List<Activity> randomList = new ArrayList<>();
        if (!allActivities.isEmpty()) {
            randomList.add(allActivities.get(random.nextInt(allActivities.size())));
        }
        return randomList;
    }
}
