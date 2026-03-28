package task3;

public class GradeRecord {
    private final String teacherName;
    private final int week;
    private final int grade;

    public GradeRecord(String teacherName, int week, int grade) {
        this.teacherName = teacherName;
        this.week = week;
        this.grade = grade;
    }

    public String getTeacherName() { return teacherName; }
    public int getWeek()           { return week; }
    public int getGrade()          { return grade; }

    @Override
    public String toString() {
        return String.format("тиждень %d | %-20s | %3d балів", week, teacherName, grade);
    }
}
