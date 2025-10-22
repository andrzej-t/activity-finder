package com.myapp.backendactivityfinder.repository;

import com.myapp.backendactivityfinder.domain.Activity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;


@Repository
public interface ActivityRepository extends CrudRepository<Activity, Long> {

    @Override
    List<Activity> findAll();

    Optional<Activity> findById(Long id);

    List<Activity> findByName(String name);

    List<Activity> findByMinTime(Integer integer);

    List<Activity> findByMaxTime(Integer integer);
}
