package ru.liga.intensitypatterns.service;

import ru.liga.intensitypatterns.model.Application;
import ru.liga.intensitypatterns.model.ScoringResult;

public class ScoringServiceProcessLog extends ScoringServiceDecorator {
    public ScoringServiceProcessLog(ScoringService scoringService) {
        super(scoringService);
    }

    @Override
    public ScoringResult getScoringResult(Application application) {
        ScoringResult scoringResult;
        scoringResult = scoringService.getScoringResult(application);
        System.out.println("Выполнен скоринг");
        return scoringResult;
    }
}
