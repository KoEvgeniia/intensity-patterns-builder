package ru.liga.intensitypatterns.service;

import ru.liga.intensitypatterns.model.Application;
import ru.liga.intensitypatterns.model.ScoringResult;

public class ScoringServiceProcessTime extends ScoringServiceDecorator {
    public ScoringServiceProcessTime(ScoringService scoringService) {
        super(scoringService);
    }

    @Override
    public ScoringResult getScoringResult(Application application) {
        long startTime = System.currentTimeMillis();
        long timeElapsed;
        ScoringResult scoringResult;
        scoringResult = scoringService.getScoringResult(application);
        timeElapsed = System.currentTimeMillis() - startTime;
        System.out.println("Время выполнения скоринга: " + timeElapsed + "мс");
        return scoringResult;
    }
}
