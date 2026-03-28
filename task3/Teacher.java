package task3;

import java.util.List;
import java.util.Random;

public class Teacher implements Runnable {

    private final String name;
    private final List<Student> assignedStudents;
    private final Journal journal;
    private final int week;
    private final Random random = new Random();

    public Teacher(String name, List<Student> assignedStudents, Journal journal, int week) {
        this.name = name;
        this.assignedStudents = assignedStudents;
        this.journal = journal;
        this.week = week;
    }

    @Override
    public void run() {
        for (Student student : assignedStudents) {
            int grade = 60 + random.nextInt(41);
            journal.addGrade(student, new GradeRecord(name, week, grade));

            try {
                Thread.sleep(random.nextInt(100));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
