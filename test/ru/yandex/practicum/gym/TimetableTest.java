package ru.yandex.practicum.gym;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.*;

public class TimetableTest {

    @Test
    void testGetTrainingSessionsForDaySingleSession() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        // Проверить, что за понедельник вернулось одно занятие
        timetable.addNewTrainingSession(singleTrainingSession);
        Assertions.assertEquals(1, timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).size());

        // Проверить, что за вторник не вернулось занятий
        Assertions.assertTrue(timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY).isEmpty());
    }

    @Test
    void testGetTrainingSessionsForDayMultipleSessions() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);
        TrainingSession thursdayAdultTrainingSession = new TrainingSession(groupAdult, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(20, 0));

        timetable.addNewTrainingSession(thursdayAdultTrainingSession);

        Group groupChild = new Group("Акробатика для детей", Age.CHILD, 60);
        TrainingSession mondayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession thursdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(13, 0));
        TrainingSession saturdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.SATURDAY, new TimeOfDay(10, 0));

        timetable.addNewTrainingSession(mondayChildTrainingSession);
        timetable.addNewTrainingSession(thursdayChildTrainingSession);
        timetable.addNewTrainingSession(saturdayChildTrainingSession);

        // Проверить, что за понедельник вернулось одно занятие
        SortedMap<TimeOfDay, List<TrainingSession>> mondayTrainings =
                timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);

        Assertions.assertEquals(1, mondayTrainings.size());

        // Проверить, что за четверг вернулось два занятия в правильном порядке: сначала в 13:00, потом в 20:00
        SortedMap<TimeOfDay, List<TrainingSession>> thursdayTrainings =
                timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY);

        Assertions.assertEquals(new TimeOfDay(13, 0), thursdayTrainings.firstKey());
        Assertions.assertEquals(new TimeOfDay(20, 0), thursdayTrainings.lastKey());

        // Проверить, что за вторник не вернулось занятий
        Assertions.assertTrue(timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY).isEmpty());
    }

    @Test
    void testGetTrainingSessionsForDayAndTime() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        List<TrainingSession> existingTraining = timetable.getTrainingSessionsForDayAndTime(
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        List<TrainingSession> nonExistentTraining = timetable.getTrainingSessionsForDayAndTime(
                DayOfWeek.MONDAY, new TimeOfDay(14, 0));

        // Проверить, что за понедельник в 13:00 вернулось одно занятие
        Assertions.assertEquals(1, existingTraining.size());

        // Проверить, что за понедельник в 14:00 не вернулось занятий
        Assertions.assertTrue(nonExistentTraining.isEmpty());
    }

    @Test
    void testGetCountByCoachesSingleCoach() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        TrainingSession mondayTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession wednesdayTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.WEDNESDAY, new TimeOfDay(12, 0));
        TrainingSession fridayTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.FRIDAY, new TimeOfDay(11, 0));

        // проверить, что у тренера 1 тренировка
        timetable.addNewTrainingSession(mondayTrainingSession);
        Assertions.assertEquals(1, timetable.getCountByCoaches().getFirst().getTrainingCounter());

        // проверить, что после добавление новых сессий у тренера теперь 3 тренировки
        timetable.addNewTrainingSession(wednesdayTrainingSession);
        timetable.addNewTrainingSession(fridayTrainingSession);
        Assertions.assertEquals(3, timetable.getCountByCoaches().getFirst().getTrainingCounter());
    }

    @Test
    void testGetCountByCoachesMultipleCoaches() {
        Timetable timetable = new Timetable();

        Group childGroup = new Group("Акробатика для детей", Age.CHILD, 60);
        Group adultGroup = new Group("Акробатика для взрослых", Age.ADULT, 60);

        Coach firstCoach = new Coach("Васильев", "Николай", "Сергеевич");
        Coach secondCoach = new Coach("Иванов", "Михаил", "Максимович");
        Coach thirdCoach = new Coach("Кузнецов", "Иван", "Николаевич");

        TrainingSession session1 = new TrainingSession(childGroup, firstCoach,
                DayOfWeek.MONDAY, new TimeOfDay(10, 0));
        TrainingSession session2 = new TrainingSession(childGroup, firstCoach,
                DayOfWeek.WEDNESDAY, new TimeOfDay(9, 0));

        TrainingSession session3 = new TrainingSession(childGroup, secondCoach,
                DayOfWeek.SUNDAY, new TimeOfDay(12, 0));
        TrainingSession session4 = new TrainingSession(childGroup, secondCoach,
                DayOfWeek.FRIDAY, new TimeOfDay(12, 0));
        TrainingSession session5 = new TrainingSession(childGroup, secondCoach,
                DayOfWeek.THURSDAY, new TimeOfDay(15, 0));
        TrainingSession session6 = new TrainingSession(adultGroup, secondCoach,
                DayOfWeek.SATURDAY, new TimeOfDay(18, 0));
        TrainingSession session7 = new TrainingSession(adultGroup, secondCoach,
                DayOfWeek.TUESDAY, new TimeOfDay(17, 0));

        TrainingSession session8 = new TrainingSession(adultGroup, thirdCoach,
                DayOfWeek.THURSDAY, new TimeOfDay(20, 0));
        TrainingSession session9 = new TrainingSession(childGroup, thirdCoach,
                DayOfWeek.FRIDAY, new TimeOfDay(11, 0));
        TrainingSession session10 = new TrainingSession(childGroup, thirdCoach,
                DayOfWeek.MONDAY, new TimeOfDay(10, 0));

        timetable.addNewTrainingSession(session1);
        timetable.addNewTrainingSession(session2);
        timetable.addNewTrainingSession(session3);
        timetable.addNewTrainingSession(session4);
        timetable.addNewTrainingSession(session5);
        timetable.addNewTrainingSession(session6);
        timetable.addNewTrainingSession(session7);
        timetable.addNewTrainingSession(session8);
        timetable.addNewTrainingSession(session9);
        timetable.addNewTrainingSession(session10);

        // проверить, что вернулось 3 тренера
        Assertions.assertEquals(3, timetable.getCountByCoaches().size());

        // проверить, что у второго тренера 5 тренировок
        Assertions.assertEquals(5, timetable.getCountByCoaches().getFirst().getTrainingCounter());

        // проверить, что у первого тренера 2 тренировок
        Assertions.assertEquals(2, timetable.getCountByCoaches().getLast().getTrainingCounter());
    }

    @Test
    void testGetCountByCoachesIfNoSessions() {
        Timetable timetable = new Timetable();
        Assertions.assertTrue(timetable.getCountByCoaches().isEmpty());
    }

    @Test
    void testAddNewTrainingSessionIfInvalidSession() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TimeOfDay time = new TimeOfDay(10, 0);

        TrainingSession onlyGroup = new TrainingSession(group, null, null, null);
        TrainingSession onlyCoach = new TrainingSession(null, coach, null, null);
        TrainingSession onlyDayOfWeek = new TrainingSession(null, null, DayOfWeek.MONDAY, null);
        TrainingSession onlyTimeOfDay = new TrainingSession(null, null, null, time);
        TrainingSession nullSession = new TrainingSession(null, null, null, null);

        timetable.addNewTrainingSession(onlyGroup);
        timetable.addNewTrainingSession(onlyCoach);
        timetable.addNewTrainingSession(onlyDayOfWeek);
        timetable.addNewTrainingSession(onlyTimeOfDay);
        timetable.addNewTrainingSession(nullSession);

        // проверить, что сессии не добавились
        for (DayOfWeek dayOfWeek : DayOfWeek.values()) {
            Assertions.assertTrue(timetable.getTrainingSessionsForDay(dayOfWeek).isEmpty());
            Assertions.assertTrue(timetable.getTrainingSessionsForDayAndTime(dayOfWeek, time).isEmpty());
        }
    }
}

