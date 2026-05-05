package com.example.fitness_app_java.service;

import com.example.fitness_app_java.dto.RecommendationRequest;
import com.example.fitness_app_java.model.Activity;
import com.example.fitness_app_java.model.Recommendation;
import com.example.fitness_app_java.model.User;
import com.example.fitness_app_java.repository.ActivityRepository;
import com.example.fitness_app_java.repository.RecommendationRepository;
import com.example.fitness_app_java.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecommendationService {
    private final RecommendationRepository recommendationRepository;
    private final UserRepository userRepository;
    private final ActivityRepository activityRepository;

    public @Nullable Recommendation generateRecommendation(RecommendationRequest request) {
        User user = userRepository.findById(request.getUserId()).orElseThrow(()-> new RuntimeException("invalid user id : "+ request.getUserId()));
        Activity activity = activityRepository.findById(request.getActivityId()).orElseThrow(()-> new RuntimeException("invalid activity id : "+ request.getActivityId()));

        Recommendation recommendation = Recommendation.builder()
                .type(request.getType())
                .recommendation(request.getRecommendation())
                .activity(activity)
                .user(user)
                .improvements(request.getImprovements())
                .suggestions(request.getSuggestions())
                .safety(request.getSafety())
                .build();

        return recommendationRepository.save(recommendation);

    }

    public @Nullable List<Recommendation> getRecommendationByUserId(String userId) {
        return recommendationRepository.findByUserId(userId);
    }

    public @Nullable List<Recommendation> getRecommendationByActivityId(String activityId) {
        return recommendationRepository.findByActivityId(activityId);
    }
}
