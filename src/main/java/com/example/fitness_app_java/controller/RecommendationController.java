package com.example.fitness_app_java.controller;

import com.example.fitness_app_java.dto.RecommendationRequest;
import com.example.fitness_app_java.model.Recommendation;
import com.example.fitness_app_java.service.RecommendationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recommendation")
@RequiredArgsConstructor
public class RecommendationController {
    public final RecommendationService recommendationService;

    @PostMapping("/generate")
    public ResponseEntity<Recommendation> generateRecommendation(@RequestBody RecommendationRequest request){
        return ResponseEntity.ok(recommendationService.generateRecommendation(request));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Recommendation>> getRecommendationByUserId(@PathVariable String userId){
        return ResponseEntity.ok(recommendationService.getRecommendationByUserId(userId));
    }

    @GetMapping("/activity/{activityId}")
    public ResponseEntity<List<Recommendation>> getRecommendationByActivityId(@PathVariable String activityId){
        return ResponseEntity.ok(recommendationService.getRecommendationByActivityId(activityId));
    }
}
