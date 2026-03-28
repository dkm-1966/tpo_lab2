package task3;

import java.util.*;

public class Journal {

    private final Map<Student, List<GradeRecord>> grades = new LinkedHashMap<>();

    public Journal(List<Student> allStudents) {
        for (Student s : allStudents) {
            grades.put(s, new ArrayList<>());
        }
    }

    public synchronized void addGrade(Student student, GradeRecord record) {
        grades.get(student).add(record);
        System.out.printf("%s виставив оцінку студенту %-20s - %d балів%n",
                record.getTeacherName(), student.getName(), record.getGrade(), record.getWeek());
    }

    public synchronized void printReport() {
        String currentGroup = "";
        for (Map.Entry<Student, List<GradeRecord>> entry : grades.entrySet()) {
            Student student = entry.getKey();
            List<GradeRecord> records = entry.getValue();

            if (!student.getGroupName().equals(currentGroup)) {
                currentGroup = student.getGroupName();
                System.out.println("\n Група: " + currentGroup);
            }

            int sum = records.stream().mapToInt(GradeRecord::getGrade).sum();
            double avg = records.isEmpty() ? 0 : (double) sum / records.size();

            System.out.printf("Студент: %-20s, Оцінок: %d, Середній бал: %.1f%n",
                    student.getName(), records.size(), avg);
            for (GradeRecord r : records) {
                System.out.println(r);
            }
        }
    }
}
