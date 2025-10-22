package com.myapp.backendactivityfinder;

import com.myapp.backendactivityfinder.domain.Activity;
import com.myapp.backendactivityfinder.service.ActivityService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.core.io.ClassPathResource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Optional;
import java.util.regex.Pattern;


@SpringBootApplication
public class ActivitiesFinderApplication {

    private static final Logger log = LoggerFactory.getLogger(ActivitiesFinderApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(ActivitiesFinderApplication.class, args);
    }

    @Bean
    CommandLineRunner initDatabase(ActivityService activityService) {
        return args -> {
            if (activityService.getAllActivities().isEmpty()) {
                try (BufferedReader reader = new BufferedReader(new InputStreamReader(new ClassPathResource("activities_db_activity.csv").getInputStream()))) {
                    String line;
                    reader.readLine();

                    Pattern pattern = Pattern.compile(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");

                    while ((line = reader.readLine()) != null) {
                        String[] parts = pattern.split(line);

                        if (parts.length != 16) {
                            log.error("Skipping malformed CSV line (expected 16 fields, got {}): {}", parts.length, line);
                            continue;
                        }

                        Long id = Long.parseLong(parts[0].trim());
                        String name = parts[1].trim().replace("\"", "");
                        String description = parts[2].trim().replace("\"", "");

                        Boolean onePerson = "1".equals(parts[3].trim());
                        Boolean twoPeople = "1".equals(parts[4].trim());
                        Boolean morePeople = "1".equals(parts[5].trim());
                        Boolean art = "1".equals(parts[6].trim());
                        Boolean educational = "1".equals(parts[7].trim());
                        Boolean motion = "1".equals(parts[8].trim());
                        Boolean outdoor = "1".equals(parts[9].trim());
                        Boolean indoor = "1".equals(parts[10].trim());
                        Boolean inCar = "1".equals(parts[11].trim());
                        Boolean summer = "1".equals(parts[12].trim());
                        Boolean winter = "1".equals(parts[13].trim());

                        Integer maxTime = Integer.parseInt(parts[14].trim());
                        Integer minTime = Integer.parseInt(parts[15].trim());

                        Activity activity = Activity.builder()
                                .id(id)
                                .name(name)
                                .description(description)
                                .minTime(minTime)
                                .maxTime(maxTime)
                                .onePerson(onePerson)
                                .twoPeople(twoPeople)
                                .morePeople(morePeople)
                                .outdoor(outdoor)
                                .indoor(indoor)
                                .summer(summer)
                                .winter(winter)
                                .inCar(inCar)
                                .educational(educational)
                                .art(art)
                                .motion(motion)
                                .build();

                        Optional<Activity> existingActivity = activityService.findById(id);
                        if (existingActivity.isEmpty()) {
                            activityService.saveActivity(activity);
                        }
                    }
                    log.info("Activities loaded from CSV successfully!");
                } catch (Exception e) {
                    log.error("Error loading activities from CSV: {}", e.getMessage(), e);
                }
            } else {
                log.info("Database already contains activities, skipping CSV import.");
            }
        };
    }
}
