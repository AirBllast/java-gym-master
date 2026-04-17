package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    private HashMap<DayOfWeek, TreeMap<TimeOfDay, ArrayList<TrainingSession>>> timetable = new HashMap<>();

    public void addNewTrainingSession(TrainingSession trainingSession) {
        //сохраняем занятие в расписании
        DayOfWeek dayOfWeek = trainingSession.getDayOfWeek();
        TimeOfDay timeOfDay = trainingSession.getTimeOfDay();

        if (!timetable.containsKey(dayOfWeek)) {
            timetable.put(dayOfWeek, new TreeMap<>());
        }
        if (!timetable.get(dayOfWeek).containsKey(timeOfDay)) {
            timetable.get(dayOfWeek).put(timeOfDay, new ArrayList<>());
        }

        timetable.get(dayOfWeek).get(timeOfDay).add(trainingSession);
    }


    public TreeMap<TimeOfDay, ArrayList<TrainingSession>> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        if (timetable == null) {
            return null;
        }
        return timetable.get(dayOfWeek);
    }


    public ArrayList<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        TreeMap<TimeOfDay, ArrayList<TrainingSession>> dayTimetable = timetable.get(dayOfWeek);
        if (dayTimetable == null) {
            return new ArrayList<>();
        }
        ArrayList<TrainingSession> trainingSessions = dayTimetable.get(timeOfDay);
        if (trainingSessions == null) {
            return new ArrayList<>();
        } else {
            return trainingSessions;
        }
    }


    public ArrayList<CounterOfTrainings> getCountByCoaches() {

        Map<Coach, Integer> coachTrainingSessionCount = new HashMap<>();

        for (TreeMap<TimeOfDay, ArrayList<TrainingSession>> trainingSessions : timetable.values()) {
            for (ArrayList<TrainingSession> list : trainingSessions.values()) {
                for (TrainingSession trainingSession : list) {
                    Coach coach = trainingSession.getCoach();
                    coachTrainingSessionCount.put(coach, coachTrainingSessionCount.getOrDefault(coach, 0) + 1);
                }
            }
        }

        ArrayList<CounterOfTrainings> counterOfTrainingSessions = new ArrayList<>();
        for (Map.Entry<Coach, Integer> entry : coachTrainingSessionCount.entrySet()) {
            counterOfTrainingSessions.add(new CounterOfTrainings(entry.getKey(), entry.getValue()));
        }

        counterOfTrainingSessions.sort(Collections.reverseOrder());

        return counterOfTrainingSessions;
    }

}
