package ru.liga.intensitypatterns.service;

import ru.liga.intensitypatterns.model.Application;
import ru.liga.intensitypatterns.model.ScoringResult;

import java.util.HashMap;
import java.util.Map;

public class ScoringServiceProxyImpl implements ScoringService{
    private static ScoringService object;
    private static Map<String, ScoringResult> applicationScoringResults;

    @Override
    public ScoringResult getScoringResult(Application application) {
        ScoringResult   scoringResult;
        if (object == null) {
            object = new ScoringServiceImpl();
        }
        if (applicationScoringResults == null) {
            applicationScoringResults = new HashMap<>();
        }

        if (applicationScoringResults.containsKey(application.getName())) {
            scoringResult = applicationScoringResults.get(application.getName());
        } else {
            scoringResult = object.getScoringResult(application);
            applicationScoringResults.put(application.getName(), scoringResult);
        }

        return scoringResult;
    }
}
