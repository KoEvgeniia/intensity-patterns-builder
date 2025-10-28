package ru.liga.intensitypatterns.model.role;

import ru.liga.intensitypatterns.model.Application;
import ru.liga.intensitypatterns.model.ApplicationStatus;

public abstract class Approver {
    abstract protected void sign(Application application);

    public final void approveProcess(Application application) {
        review(application);
        approve(application);
        sign(application);
    }

    private void review(Application application) {
        application.setStatus(ApplicationStatus.PROCESSING);
    }

    private void approve(Application application) {
        application.setStatus(ApplicationStatus.APPROVED);
    }
}
