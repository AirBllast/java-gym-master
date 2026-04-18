package ru.yandex.practicum.gym;

public class CounterOfTrainings implements Comparable<CounterOfTrainings> {
    private Coach coach;
    private int trainingSessionCount;

    public CounterOfTrainings(Coach coach, int trainingSessionCount) {
        this.coach = coach;
        this.trainingSessionCount = trainingSessionCount;
    }

    @Override
    public int compareTo(CounterOfTrainings o) {
        return Integer.compare(this.trainingSessionCount, o.trainingSessionCount);
    }

    public Coach getCoach() {
        return coach;
    }

    public int getTrainingSessionCount() {
        return trainingSessionCount;
    }

}
