package ru.liga.intensitypatterns.service;

public abstract class ScoringServiceDecorator implements ScoringService {
    protected ScoringService scoringService;

    public ScoringServiceDecorator(ScoringService scoringService) {
        this.scoringService = scoringService;
    }
}
