package com.myapp.backendactivityfinder.repository;

import com.myapp.backendactivityfinder.domain.Activity;
import com.myapp.backendactivityfinder.service.ActivityService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;


@DataJpaTest
class ActivityRepositoryTest {

    @Autowired
    private ActivityRepository activityRepository;

    @MockBean
    private ActivityService activityService;

    private Activity createTestActivity(String name) {
        return Activity.builder()
                .name(name)
                .description("Description for " + name)
                .minTime(10)
                .maxTime(30)
                .onePerson(false)
                .twoPeople(false)
                .morePeople(false)
                .outdoor(false)
                .indoor(true)
                .summer(false)
                .winter(false)
                .inCar(false)
                .educational(false)
                .art(false)
                .motion(false)
                .build();
    }

    @Test
    void testSaveAndFindById() {
        // Given
        Activity activity = createTestActivity("Test Activity");

        // When
        activityRepository.save(activity);
        Optional<Activity> foundActivity = activityRepository.findById(activity.getId());

        // Then
        assertTrue(foundActivity.isPresent());
        assertEquals("Test Activity", foundActivity.get().getName());
        assertEquals(activity.getDescription(), foundActivity.get().getDescription());
    }

    @Test
    void testFindAll() {
        // Given
        activityRepository.save(createTestActivity("Activity 1"));
        activityRepository.save(createTestActivity("Activity 2"));

        // When
        List<Activity> activities = activityRepository.findAll();

        // Then
        assertEquals(2, activities.size());
    }

    @Test
    void testFindByName() {
        // Given
        activityRepository.save(createTestActivity("Unique Name"));
        activityRepository.save(createTestActivity("Another Activity"));

        // When
        List<Activity> foundActivities = activityRepository.findByName("Unique Name");

        // Then
        assertEquals(1, foundActivities.size());
        assertEquals("Unique Name", foundActivities.get(0).getName());
    }

    @Test
    void testFindByName_NotFound() {
        // Given
        activityRepository.save(createTestActivity("Unique Name"));

        // When
        List<Activity> foundActivities = activityRepository.findByName("NonExistent Name");

        // Then
        assertTrue(foundActivities.isEmpty());
    }

    @Test
    void testFindByMinTime() {
        // Given
        Activity activityMin10 = createTestActivity("Activity Min 10");
        activityMin10.setMinTime(10);
        activityRepository.save(activityMin10);

        Activity activityMin20 = createTestActivity("Activity Min 20");
        activityMin20.setMinTime(20);
        activityRepository.save(activityMin20);

        // When
        List<Activity> foundActivities = activityRepository.findByMinTime(10);

        // Then
        assertEquals(1, foundActivities.size());
        assertEquals("Activity Min 10", foundActivities.get(0).getName());
    }

    @Test
    void testFindByMaxTime() {
        // Given
        Activity activityMax30 = createTestActivity("Activity Max 30");
        activityMax30.setMaxTime(30);
        activityRepository.save(activityMax30);

        Activity activityMax40 = createTestActivity("Activity Max 40");
        activityMax40.setMaxTime(40);
        activityRepository.save(activityMax40);

        // When
        List<Activity> foundActivities = activityRepository.findByMaxTime(30);

        // Then
        assertEquals(1, foundActivities.size());
        assertEquals("Activity Max 30", foundActivities.get(0).getName());
    }
}
