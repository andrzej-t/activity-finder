package com.myapp.backendactivityfinder.mapper;

import com.myapp.backendactivityfinder.domain.Activity;
import com.myapp.backendactivityfinder.domain.ActivityDto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;


@ExtendWith(MockitoExtension.class)
class ActivityMapperTest {

    @InjectMocks
    private ActivityMapper activityMapper;

    @Test
    void testMapToActivityDto() {
        // Given
        Activity activity = Activity.builder()
                .id(1L)
                .name("Reading")
                .description("Read a book")
                .minTime(30)
                .maxTime(60)
                .onePerson(true)
                .twoPeople(false)
                .morePeople(false)
                .outdoor(false)
                .indoor(true)
                .summer(true)
                .winter(true)
                .inCar(false)
                .educational(true)
                .art(false)
                .motion(false)
                .build();

        // When
        ActivityDto activityDto = activityMapper.mapToActivityDto(activity);

        // Then
        assertNotNull(activityDto);
        assertEquals(1L, activityDto.getId());
        assertEquals("Reading", activityDto.getName());
        assertEquals("Read a book", activityDto.getDescription());
        assertEquals(30, activityDto.getMinTime());
        assertEquals(60, activityDto.getMaxTime());
        assertEquals(true, activityDto.getOnePerson());
        assertEquals(false, activityDto.getTwoPeople());
        assertEquals(false, activityDto.getMorePeople());
        assertEquals(false, activityDto.getOutdoor());
        assertEquals(true, activityDto.getIndoor());
        assertEquals(true, activityDto.getSummer());
        assertEquals(true, activityDto.getWinter());
        assertEquals(false, activityDto.getInCar());
        assertEquals(true, activityDto.getEducational());
        assertEquals(false, activityDto.getArt());
        assertEquals(false, activityDto.getMotion());
    }

    @Test
    void testMapToActivityDtoList() {
        // Given
        Activity activity1 = Activity.builder().id(1L).name("Reading").build();
        Activity activity2 = Activity.builder().id(2L).name("Hiking").build();
        List<Activity> activityList = Arrays.asList(activity1, activity2);

        // When
        List<ActivityDto> activityDtoList = activityMapper.mapToActivityDtoList(activityList);

        // Then
        assertNotNull(activityDtoList);
        assertEquals(2, activityDtoList.size());
        assertEquals(1L, activityDtoList.get(0).getId());
        assertEquals("Reading", activityDtoList.get(0).getName());
        assertEquals(2L, activityDtoList.get(1).getId());
        assertEquals("Hiking", activityDtoList.get(1).getName());
    }

    @Test
    void testMapToActivityDtoList_EmptyList() {
        // Given
        List<Activity> activityList = Collections.emptyList();

        // When
        List<ActivityDto> activityDtoList = activityMapper.mapToActivityDtoList(activityList);

        // Then
        assertNotNull(activityDtoList);
        assertEquals(0, activityDtoList.size());
    }
}
