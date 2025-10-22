package com.myapp.backendactivityfinder.controller;

import com.myapp.backendactivityfinder.domain.Activity;
import com.myapp.backendactivityfinder.domain.ActivityDto;
import com.myapp.backendactivityfinder.facade.ActivityFacade;
import com.myapp.backendactivityfinder.service.ActivityService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(ActivityController.class)
class ActivityControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ActivityFacade activityFacade;

    @MockBean
    private ActivityService activityService;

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

    @Test
    void testGetActivities() throws Exception {
        // Given
        ActivityDto activityDto1 = new ActivityDto(1L, "Reading", "Read a book", true, false, false, false, true, true, true, false, true, false, false, 30, 60);
        ActivityDto activityDto2 = new ActivityDto(2L, "Hiking", "Go for a hike", false, true, true, true, false, true, true, false, false, false, true, 60, 180);
        List<ActivityDto> activityDtoList = Arrays.asList(activityDto1, activityDto2);

        when(activityFacade.showActivities()).thenReturn(activityDtoList);

        // When & Then
        mockMvc.perform(get("/v1/activities")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].id", is(1)))
                .andExpect(jsonPath("$[0].name", is("Reading")))
                .andExpect(jsonPath("$[1].id", is(2)))
                .andExpect(jsonPath("$[1].name", is("Hiking")));
    }

    @Test
    void testGetActivities_EmptyList() throws Exception {
        // Given
        when(activityFacade.showActivities()).thenReturn(Collections.emptyList());

        // When & Then
        mockMvc.perform(get("/v1/activities")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }

    @Test
    void testGetFilteredActivities_SingleFilter() throws Exception {
        // Given
        ActivityDto activityDto1 = new ActivityDto(1L, "Reading", "Read a book", true, false, false, false, true, true, true, false, true, false, false, 30, 60);
        List<ActivityDto> filteredList = Collections.singletonList(activityDto1);
        List<String> filters = Collections.singletonList("onePerson");

        when(activityFacade.showFilteredActivities(filters)).thenReturn(filteredList);

        // When & Then
        mockMvc.perform(get("/v1/activities/filtered")
                        .param("filters", "onePerson")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].name", is("Reading")));
    }

    @Test
    void testGetFilteredActivities_MultipleFilters() throws Exception {
        // Given
        ActivityDto activityDto1 = new ActivityDto(3L, "Museum Visit", "Explore a museum", true, true, true, false, true, true, true, true, true, true, false, 90, 240);
        List<ActivityDto> filteredList = Collections.singletonList(activityDto1);
        List<String> filters = Arrays.asList("educational", "indoor");

        when(activityFacade.showFilteredActivities(filters)).thenReturn(filteredList);

        // When & Then
        mockMvc.perform(get("/v1/activities/filtered")
                        .param("filters", "educational", "indoor")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].name", is("Museum Visit")));
    }

    @Test
    void testGetFilteredActivities_NoFiltersProvided() throws Exception {
        // Given
        ActivityDto activityDto1 = new ActivityDto(1L, "Reading", "Read a book", true, false, false, false, true, true, true, false, true, false, false, 30, 60);
        ActivityDto activityDto2 = new ActivityDto(2L, "Hiking", "Go for a hike", false, true, true, true, false, true, true, false, false, false, true, 60, 180);
        List<ActivityDto> allActivities = Arrays.asList(activityDto1, activityDto2);

        when(activityFacade.showFilteredActivities(null)).thenReturn(allActivities);

        // When & Then
        mockMvc.perform(get("/v1/activities/filtered")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    void testGetFilteredActivities_NoMatchingActivities() throws Exception {
        // Given
        List<String> filters = Arrays.asList("nonExisting", "filter");
        when(activityFacade.showFilteredActivities(filters)).thenReturn(Collections.emptyList());

        // When & Then
        mockMvc.perform(get("/v1/activities/filtered")
                        .param("filters", "nonExisting", "filter")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }

    @Test
    void testGetRandomActivities() throws Exception {
        // Given
        Activity activity = createTestActivity(1L, "Random Activity");
        when(activityFacade.showRandomAct()).thenReturn(Collections.singletonList(activity));

        // When & Then
        mockMvc.perform(get("/v1/random")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].id", is(1)))
                .andExpect(jsonPath("$[0].name", is("Random Activity")));
    }

    @Test
    void testGetNameActivities() throws Exception {
        // Given
        Activity activity = createTestActivity(1L, "Name Activity");
        when(activityFacade.showNameAct()).thenReturn(Collections.singletonList(activity));

        // When & Then
        mockMvc.perform(get("/v1/name")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].id", is(1)))
                .andExpect(jsonPath("$[0].name", is("Name Activity")));
    }

    @Test
    void testGetMinTimeActivities() throws Exception {
        // Given
        Activity activity = createTestActivity(1L, "Min Time Activity");
        when(activityFacade.showMinTimeAct()).thenReturn(Collections.singletonList(activity));

        // When & Then
        mockMvc.perform(get("/v1/min")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].id", is(1)))
                .andExpect(jsonPath("$[0].name", is("Min Time Activity")));
    }

    @Test
    void testGetMaxTimeActivities() throws Exception {
        // Given
        Activity activity = createTestActivity(1L, "Max Time Activity");
        when(activityFacade.showMaxTimeAct()).thenReturn(Collections.singletonList(activity));

        // When & Then
        mockMvc.perform(get("/v1/max")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].id", is(1)))
                .andExpect(jsonPath("$[0].name", is("Max Time Activity")));
    }

    @Test
    void testGetNewestActivities() throws Exception {
        // Given
        Activity activity = createTestActivity(1L, "Newest Activity");
        when(activityFacade.showNewestAct()).thenReturn(Collections.singletonList(activity));

        // When & Then
        mockMvc.perform(get("/v1/newest")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].id", is(1)))
                .andExpect(jsonPath("$[0].name", is("Newest Activity")));
    }
}
