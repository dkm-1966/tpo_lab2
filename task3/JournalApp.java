package task3;

import java.util.*;

public class JournalApp {
        static final int WEEKS = 3;

        public static void main(String[] args) throws InterruptedException {
                List<Student> group1 = Arrays.asList(
                                new Student("Кравець Максим", "Група-1"),
                                new Student("Данилюк Олексій", "Група-1"),
                                new Student("Ткаченко Владислав", "Група-1"),
                                new Student("Романюк Анна", "Група-1"),
                                new Student("Захарчук Софія", "Група-1"));

                List<Student> group2 = Arrays.asList(
                                new Student("Бойко Назар", "Група-2"),
                                new Student("Климчук Оксана", "Група-2"),
                                new Student("Гнатюк Артем", "Група-2"),
                                new Student("Федоренко Ірина", "Група-2"),
                                new Student("Семенюк Денис", "Група-2"));

                List<Student> group3 = Arrays.asList(
                                new Student("Марченко Юлія", "Група-3"),
                                new Student("Пилипенко Богдан", "Група-3"),
                                new Student("Остапенко Роман", "Група-3"),
                                new Student("Яремчук Катерина", "Група-3"),
                                new Student("Чорний Дмитро", "Група-3"));

                List<Student> allStudents = new ArrayList<>();
                allStudents.addAll(group1);
                allStudents.addAll(group2);
                allStudents.addAll(group3);

                Journal journal = new Journal(allStudents);

                for (int week = 1; week <= WEEKS; week++) {
                        System.out.println("\nтиждень " + week);

                        Thread lecturerThread = new Thread(
                                        new Teacher("Лектор Гончаренко", allStudents, journal, week),
                                        "Лектор");

                        Thread assistant1Thread = new Thread(
                                        new Teacher("Асистент Кузьменко", group1, journal, week),
                                        "Асистент-1");
                        Thread assistant2Thread = new Thread(
                                        new Teacher("Асистент Руденко", group2, journal, week),
                                        "Асистент-2");
                        Thread assistant3Thread = new Thread(
                                        new Teacher("Асистент Савчук", group3, journal, week),
                                        "Асистент-3");

                        lecturerThread.start();
                        assistant1Thread.start();
                        assistant2Thread.start();
                        assistant3Thread.start();

                        lecturerThread.join();
                        assistant1Thread.join();
                        assistant2Thread.join();
                        assistant3Thread.join();
                }
                journal.printReport();
        }
}