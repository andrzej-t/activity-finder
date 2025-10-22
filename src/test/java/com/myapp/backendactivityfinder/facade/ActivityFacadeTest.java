package com.myapp.backendactivityfinder.facade;

import com.myapp.backendactivityfinder.domain.Activity;
import com.myapp.backendactivityfinder.domain.ActivityDto;
import com.myapp.backendactivityfinder.mapper.ActivityMapper;
import com.myapp.backendactivityfinder.service.ActivityService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ActivityFacadeTest {

    @Mock
    private ActivityService activityService;

    @Mock
    private ActivityMapper activityMapper;

    @InjectMocks
    private ActivityFacade activityFacade;

    private Activity createTestActivity(Long id, String name) {
        return Activity.builder()
                .id(id)
                .name(name)
                .description("Description for " + name)
                .onePerson(false)
                .twoPeople(false)
                .morePeople(false)
                .art(false)
                .educational(false)
                .motion(false)
                .outdoor(false)
                .indoor(true)
                .inCar(false)
                .summer(false)
                .winter(false)
                .minTime(10)
                .maxTime(30)
                .build();
    }

    private ActivityDto createTestActivityDto(Long id, String name) {
        return ActivityDto.builder()
                .id(id)
                .name(name)
                .description("Description for " + name)
                .onePerson(false)
                .twoPeople(false)
                .morePeople(false)
                .art(false)
                .educational(false)
                .motion(false)
                .outdoor(false)
                .indoor(true)
                .inCar(false)
                .summer(false)
                .winter(false)
                .minTime(10)
                .maxTime(30)
                .build();
    }

    @Test
    void showActivities_shouldReturnMappedDtos() {
        // Given
        Activity activity1 = createTestActivity(1L, "Test Activity 1");
        Activity activity2 = createTestActivity(2L, "Test Activity 2");
        List<Activity> activities = Arrays.asList(activity1, activity2);

        ActivityDto activityDto1 = createTestActivityDto(1L, "Test Activity 1");
        ActivityDto activityDto2 = createTestActivityDto(2L, "Test Activity 2");
        List<ActivityDto> activityDtos = Arrays.asList(activityDto1, activityDto2);

        when(activityService.getAllActivities()).thenReturn(activities);
        when(activityMapper.mapToActivityDtoList(activities)).thenReturn(activityDtos);

        // When
        List<ActivityDto> result = activityFacade.showActivities();

        // Then
        assertEquals(2, result.size());
        assertEquals("Test Activity 1", result.get(0).getName());
        assertEquals("Test Activity 2", result.get(1).getName());
    }

    @Test
    void showNewestAct_shouldReturnActivities() {
        // Given
        Activity activity = createTestActivity(1L, "Newest Activity");
        List<Activity> newestActivities = Collections.singletonList(activity);

        when(activityService.getNewestAct()).thenReturn(newestActivities);

        // When
        List<Activity> result = activityFacade.showNewestAct();

        // Then
        assertEquals(1, result.size());
        assertEquals("Newest Activity", result.get(0).getName());
    }

    @Test
    void showRandomAct_shouldReturnActivities() {
        // Given
        Activity activity = createTestActivity(1L, "Random Activity");
        List<Activity> randomActivities = Collections.singletonList(activity);

        when(activityService.getRandomAct()).thenReturn(randomActivities);

        // When
        List<Activity> result = activityFacade.showRandomAct();

        // Then
        assertEquals(1, result.size());
        assertEquals("Random Activity", result.get(0).getName());
    }

    @Test
    void showNameAct_shouldReturnActivities() {
        // Given
        Activity activity = createTestActivity(1L, "Named Activity");
        List<Activity> namedActivities = Collections.singletonList(activity);

        when(activityService.getNameAct()).thenReturn(namedActivities);

        // When
        List<Activity> result = activityFacade.showNameAct();

        // Then
        assertEquals(1, result.size());
        assertEquals("Named Activity", result.get(0).getName());
    }

    @Test
    void showMinTimeAct_shouldReturnActivities() {
        // Given
        Activity activity = createTestActivity(1L, "Min Time Activity");
        List<Activity> minTimeActivities = Collections.singletonList(activity);

        when(activityService.getMinTimeAct()).thenReturn(minTimeActivities);

        // When
        List<Activity> result = activityFacade.showMinTimeAct();

        // Then
        assertEquals(1, result.size());
        assertEquals("Min Time Activity", result.get(0).getName());
    }

    @Test
    void showMaxTimeAct_shouldReturnActivities() {
        // Given
        Activity activity = createTestActivity(1L, "Max Time Activity");
        List<Activity> maxTimeActivities = Collections.singletonList(activity);

        when(activityService.getMaxTimeAct()).thenReturn(maxTimeActivities);

        // When
        List<Activity> result = activityFacade.showMaxTimeAct();

        // Then
        assertEquals(1, result.size());
        assertEquals("Max Time Activity", result.get(0).getName());
    }

    @Test
    void showFilteredActivities_shouldReturnMappedDtos() {
        // Given
        List<String> filters = Collections.singletonList("onePerson");
        Activity filteredActivity = createTestActivity(1L, "Filtered Activity");
        List<Activity> filteredActivities = Collections.singletonList(filteredActivity);

        ActivityDto filteredActivityDto = createTestActivityDto(1L, "Filtered Activity");
        List<ActivityDto> filteredActivityDtos = Collections.singletonList(filteredActivityDto);


        when(activityService.filterActivities(filters)).thenReturn(filteredActivities);
        when(activityMapper.mapToActivityDtoList(filteredActivities)).thenReturn(filteredActivityDtos);

        // When
        List<ActivityDto> result = activityFacade.showFilteredActivities(filters);

        // Then
        assertEquals(1, result.size());
        assertEquals("Filtered Activity", result.get(0).getName());
    }
}
