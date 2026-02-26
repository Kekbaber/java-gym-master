package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    private final Map<DayOfWeek, SortedMap<TimeOfDay, List<TrainingSession>>> timetable = new HashMap<>();
    private final Map<Coach, CoachStatistic> coachStatistics = new HashMap<>();

    public void addNewTrainingSession(TrainingSession trainingSession) {
        if (isInvalidSession(trainingSession)) {
            return;
        }

        DayOfWeek dayOfWeek = trainingSession.getDayOfWeek();
        TimeOfDay timeOfDay = trainingSession.getTimeOfDay();

        SortedMap<TimeOfDay, List<TrainingSession>> daySchedule  =
                timetable.computeIfAbsent(dayOfWeek, k -> new TreeMap<>());

        List<TrainingSession> sessionsAtTime = daySchedule.computeIfAbsent(timeOfDay, k -> new ArrayList<>());
        sessionsAtTime.add(trainingSession);

        countCoachStatistic(trainingSession.getCoach());
    }

    private boolean isInvalidSession(TrainingSession session) {
        return session == null
                || session.getDayOfWeek() == null
                || session.getTimeOfDay() == null
                || session.getGroup() == null
                || session.getCoach() == null;
    }

    private void countCoachStatistic(Coach coach) {
        CoachStatistic coachStatistic = coachStatistics.computeIfAbsent(coach, CoachStatistic::new);
        coachStatistic.incrementTrainingCount();
    }

    public SortedMap<TimeOfDay, List<TrainingSession>> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        SortedMap<TimeOfDay, List<TrainingSession>> result = timetable.getOrDefault(dayOfWeek, Collections.emptySortedMap());
        return new TreeMap<>(result);
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        List<TrainingSession> result = timetable.getOrDefault(dayOfWeek, Collections.emptySortedMap())
                .getOrDefault(timeOfDay, Collections.emptyList());
        return new ArrayList<>(result);
    }

    public List<CoachStatistic> getCountByCoaches() {
        List<CoachStatistic> result = new ArrayList<>(coachStatistics.values());
        result.sort(Comparator.comparingInt(CoachStatistic::getTrainingCounter).reversed());
        return new ArrayList<>(result);
    }
}
