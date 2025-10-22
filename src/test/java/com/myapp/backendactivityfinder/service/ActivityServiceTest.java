package com.myapp.backendactivityfinder.service;

import com.myapp.backendactivityfinder.domain.Activity;
import com.myapp.backendactivityfinder.repository.ActivityRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class ActivityServiceTest {

    @Mock
    private ActivityRepository activityRepository;

    @InjectMocks
    private ActivityService activityService;

    private Activity activity1;
    private Activity activity2;
    private Activity activity3;
    private Activity activity4;
    private Activity activity5;
    private Activity activity6;
    private List<Activity> allActivities;

    @BeforeEach
    void setUp() {
        activity1 = Activity.builder().id(1L).name("Reading").description("Read a book").minTime(30).maxTime(60)
                .onePerson(true).twoPeople(false).morePeople(false).outdoor(false).indoor(true)
                .summer(true).winter(true).inCar(false).educational(true).art(false).motion(false)
                .build();
        activity2 = Activity.builder().id(2L).name("Hiking").description("Go for a hike").minTime(60).maxTime(180)
                .onePerson(false).twoPeople(true).morePeople(true).outdoor(true).indoor(false)
                .summer(true).winter(true).inCar(false).educational(false).art(false).motion(true)
                .build();
        activity3 = Activity.builder().id(3L).name("Museum Visit").description("Explore a museum").minTime(90).maxTime(240)
                .onePerson(true).twoPeople(true).morePeople(true).outdoor(false).indoor(true)
                .summer(true).winter(true).inCar(true).educational(true).art(true).motion(false)
                .build();
        activity4 = Activity.builder().id(4L).name("Skiing").description("Go skiing").minTime(120).maxTime(360)
                .onePerson(false).twoPeople(true).morePeople(true).outdoor(true).indoor(false)
                .summer(false).winter(true).inCar(true).educational(false).art(false).motion(true)
                .build();
        activity5 = Activity.builder().id(5L).name("Painting").description("Paint a picture").minTime(60).maxTime(120)
                .onePerson(true).twoPeople(false).morePeople(false).outdoor(false).indoor(true)
                .summer(true).winter(true).inCar(false).educational(true).art(true).motion(false)
                .build();
        activity6 = Activity.builder().id(6L).name("Camping").description("Camp outdoors").minTime(300).maxTime(1440)
                .onePerson(false).twoPeople(true).morePeople(true).outdoor(true).indoor(false)
                .summer(true).winter(false).inCar(true).educational(false).art(false).motion(false)
                .build();
        allActivities = new ArrayList<>(Arrays.asList(activity1, activity2, activity3, activity4, activity5, activity6));
    }

    @Test
    void testSaveActivity() {
        // Given
        Activity newActivity = Activity.builder().id(7L).name("New Activity").build();

        // When
        activityService.saveActivity(newActivity);

        // Then
        verify(activityRepository, times(1)).save(newActivity);
    }

    @Test
    void testFindById() {
        // Given
        when(activityRepository.findById(1L)).thenReturn(Optional.of(activity1));

        // When
        Optional<Activity> foundActivity = activityService.findById(1L);

        // Then
        assertTrue(foundActivity.isPresent());
        assertEquals(activity1, foundActivity.get());
    }

    @Test
    void testFindById_NotFound() {
        // Given
        when(activityRepository.findById(99L)).thenReturn(Optional.empty());

        // When
        Optional<Activity> foundActivity = activityService.findById(99L);

        // Then
        assertFalse(foundActivity.isPresent());
    }

    @Test
    void testGetAllActivities() {
        // Given
        when(activityRepository.findAll()).thenReturn(allActivities);

        // When
        List<Activity> activities = activityService.getAllActivities();

        // Then
        assertEquals(6, activities.size());
        assertEquals(allActivities, activities);
    }

    @Test
    void testGetNameAct_withNullParameter() {
        // Given
        when(activityRepository.findByName(null)).thenReturn(Collections.emptyList());

        // When
        List<Activity> activities = activityService.getNameAct();

        // Then
        assertTrue(activities.isEmpty());
        verify(activityRepository, times(1)).findByName(null);
    }

    @Test
    void testGetMinTimeAct_withNullParameter() {
        // Given
        when(activityRepository.findByMinTime(null)).thenReturn(Collections.emptyList());

        // When
        List<Activity> activities = activityService.getMinTimeAct();

        // Then
        assertTrue(activities.isEmpty());
        verify(activityRepository, times(1)).findByMinTime(null);
    }

    @Test
    void testGetMaxTimeAct_withNullParameter() {
        // Given
        when(activityRepository.findByMaxTime(null)).thenReturn(Collections.emptyList());

        // When
        List<Activity> activities = activityService.getMaxTimeAct();

        // Then
        assertTrue(activities.isEmpty());
        verify(activityRepository, times(1)).findByMaxTime(null);
    }

    @Test
    void testFilterActivities_NoFilters() {
        // Given
        when(activityRepository.findAll()).thenReturn(allActivities);
        List<String> filters = Collections.emptyList();

        // When
        List<Activity> filteredActivities = activityService.filterActivities(filters);

        // Then
        assertEquals(6, filteredActivities.size());
        assertEquals(allActivities, filteredActivities);
    }

    @Test
    void testFilterActivities_NullFilters() {
        // Given
        when(activityRepository.findAll()).thenReturn(allActivities);
        List<String> filters = null;

        // When
        List<Activity> filteredActivities = activityService.filterActivities(filters);

        // Then
        assertEquals(6, filteredActivities.size());
        assertEquals(allActivities, filteredActivities);
    }

    @Test
    void testFilterActivities_SingleFilterOnePerson() {
        // Given
        when(activityRepository.findAll()).thenReturn(allActivities);
        List<String> filters = Collections.singletonList("onePerson");

        // When
        List<Activity> filteredActivities = activityService.filterActivities(filters);

        // Then
        assertEquals(3, filteredActivities.size());
        assertTrue(filteredActivities.contains(activity1));
        assertTrue(filteredActivities.contains(activity3));
        assertTrue(filteredActivities.contains(activity5));
        assertFalse(filteredActivities.contains(activity2));
    }

    @Test
    void testFilterActivities_MultipleFiltersOutdoorAndSummer() {
        // Given
        when(activityRepository.findAll()).thenReturn(allActivities);
        List<String> filters = Arrays.asList("outdoor", "summer");

        // When
        List<Activity> filteredActivities = activityService.filterActivities(filters);

        // Then
        assertEquals(2, filteredActivities.size());
        assertTrue(filteredActivities.contains(activity2));
        assertTrue(filteredActivities.contains(activity6));
    }

    @Test
    void testFilterActivities_NoMatchingFilters() {
        // Given
        when(activityRepository.findAll()).thenReturn(allActivities);
        List<String> filters = Arrays.asList("onePerson", "outdoor", "educational", "winter");

        // When
        List<Activity> filteredActivities = activityService.filterActivities(filters);

        // Then
        assertTrue(filteredActivities.isEmpty());
    }

    @Test
    void testFilterActivities_InvalidFilterName() {
        // Given
        when(activityRepository.findAll()).thenReturn(allActivities);
        List<String> filters = Arrays.asList("onePerson", "invalidFilter");

        // When
        List<Activity> filteredActivities = activityService.filterActivities(filters);

        // Then
        assertEquals(3, filteredActivities.size());
        assertTrue(filteredActivities.contains(activity1));
        assertTrue(filteredActivities.contains(activity3));
        assertTrue(filteredActivities.contains(activity5));
    }

    @Test
    void testGetNewestAct_LessThanFiveActivities() {
        // Given
        List<Activity> shortList = Arrays.asList(activity1, activity2, activity3);
        when(activityRepository.findAll()).thenReturn(shortList);

        // When
        List<Activity> newestActivities = activityService.getNewestAct();

        // Then
        assertEquals(3, newestActivities.size());
        assertEquals(shortList, newestActivities);
    }

    @Test
    void testGetNewestAct_MoreThanFiveActivities() {
        // Given
        when(activityRepository.findAll()).thenReturn(allActivities);

        // When
        List<Activity> newestActivities = activityService.getNewestAct();

        // Then
        assertEquals(5, newestActivities.size());
        assertEquals(Arrays.asList(activity2, activity3, activity4, activity5, activity6), newestActivities);
    }

    @Test
    void testGetNewestAct_ExactlyFiveActivities() {
        // Given
        List<Activity> fiveActivities = Arrays.asList(activity1, activity2, activity3, activity4, activity5);
        when(activityRepository.findAll()).thenReturn(fiveActivities);

        // When
        List<Activity> newestActivities = activityService.getNewestAct();

        // Then
        assertEquals(5, newestActivities.size());
        assertEquals(fiveActivities, newestActivities);
    }

    @Test
    void testGetNewestAct_EmptyList() {
        // Given
        when(activityRepository.findAll()).thenReturn(Collections.emptyList());

        // When
        List<Activity> newestActivities = activityService.getNewestAct();

        // Then
        assertTrue(newestActivities.isEmpty());
    }

    @Test
    void testGetRandomAct_EmptyList() {
        // Given
        when(activityRepository.findAll()).thenReturn(Collections.emptyList());

        // When
        List<Activity> randomActivities = activityService.getRandomAct();

        // Then
        assertTrue(randomActivities.isEmpty());
    }

    @Test
    void testGetRandomAct_NonEmptyList() {
        // Given
        when(activityRepository.findAll()).thenReturn(allActivities);

        // When
        List<Activity> randomActivities = activityService.getRandomAct();

        // Then
        assertEquals(1, randomActivities.size());
        assertTrue(allActivities.contains(randomActivities.get(0)));
    }
}
