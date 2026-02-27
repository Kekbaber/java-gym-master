package ru.yandex.practicum.gym;

import java.util.Objects;

public class CoachStatistic {
    private Coach coach;
    private int trainingCounter;

    public CoachStatistic(Coach coach) {
        this.coach = coach;
    }

    public void incrementTrainingCount() {
        trainingCounter++;
    }

    public Coach getCoach() {
        return coach;
    }

    public int getTrainingCounter() {
        return trainingCounter;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        CoachStatistic that = (CoachStatistic) o;
        return trainingCounter == that.trainingCounter && Objects.equals(coach, that.coach);
    }

    @Override
    public int hashCode() {
        return Objects.hash(coach, trainingCounter);
    }
}
