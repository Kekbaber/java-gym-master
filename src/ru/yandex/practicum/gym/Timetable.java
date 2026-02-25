package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    private final Map<DayOfWeek, SortedMap<TimeOfDay, List<TrainingSession>>> timetable = new HashMap<>();
    private final Map<Coach, CoachStatistic> coachStatistics = new HashMap<>();

    public void addNewTrainingSession(TrainingSession trainingSession) {
        DayOfWeek dayOfWeek = trainingSession.getDayOfWeek();
        TimeOfDay timeOfDay = trainingSession.getTimeOfDay();

        SortedMap<TimeOfDay, List<TrainingSession>> daySchedule  =
                timetable.computeIfAbsent(dayOfWeek, k -> new TreeMap<>());

        List<TrainingSession> sessionsAtTime = daySchedule.computeIfAbsent(timeOfDay, k -> new ArrayList<>());
        sessionsAtTime.add(trainingSession);

        countCoachStatistic(trainingSession.getCoach());
    }

    private void countCoachStatistic(Coach coach) {
        CoachStatistic coachStatistic = coachStatistics.computeIfAbsent(coach, CoachStatistic::new);
        coachStatistic.incrementTrainingCount();
    }

    public SortedMap<TimeOfDay, List<TrainingSession>> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        return timetable.getOrDefault(dayOfWeek, new TreeMap<>());
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        return timetable.getOrDefault(dayOfWeek, new TreeMap<>()).getOrDefault(timeOfDay, new ArrayList<>());
    }

    public List<CoachStatistic> getCountByCoaches() {
        List<CoachStatistic> result = new ArrayList<>(coachStatistics.values());
        result.sort(Comparator.comparingInt(CoachStatistic::getTrainingCounter).reversed());
        return result;
    }
}
