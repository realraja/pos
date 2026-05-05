package com.example.fitness_app_java.service;

import com.example.fitness_app_java.dto.ActivityRequest;
import com.example.fitness_app_java.dto.ActivityResponse;
import com.example.fitness_app_java.model.Activity;
import com.example.fitness_app_java.model.User;
import com.example.fitness_app_java.repository.ActivityRepository;
import com.example.fitness_app_java.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ActivityService {
    private final ActivityRepository activityRepository;
    private final UserRepository userRepository;

    public @Nullable ActivityResponse trackActivity(ActivityRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("Invalid User : "+ request.getUserId()));
        Activity activity = Activity.builder()
                .type(request.getType())
                .duration(request.getDuration())
                .caloriesBurned(request.getCaloriesBurned())
                .startDate(request.getStartDate())
                .additionalMetrics(request.getAdditionalMetrics())
                .user(user)
                .build();

        return mapToResponse(activityRepository.save(activity));
    }

    private @Nullable ActivityResponse mapToResponse(Activity savedActivity) {
        ActivityResponse activityResponse = new ActivityResponse();
        activityResponse.setId(savedActivity.getId());
        activityResponse.setType(savedActivity.getType());
        activityResponse.setDuration(savedActivity.getDuration());
        activityResponse.setAdditionalMetrics(savedActivity.getAdditionalMetrics());
        activityResponse.setCaloriesBurned(savedActivity.getCaloriesBurned());
        activityResponse.setStartDate(savedActivity.getStartDate());
        activityResponse.setCreatedAt(savedActivity.getCreatedAt());
        activityResponse.setUpdatedAt(savedActivity.getUpdatedAt());
        activityResponse.setUserId(savedActivity.getUser().getId());

        return activityResponse;
    }

    public List<ActivityResponse> getUserActivities(String userId) {
        List<Activity> activities = activityRepository.findByUserId(userId);
        return activities.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
}
