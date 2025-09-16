import java.io.Serializable;
import java.util.ArrayList;

public class Student implements Serializable {
    private String name;
    private ArrayList<Integer> grades;

    public Student(String name) {
        this.name = name;
        this.grades = new ArrayList<>();
    }

    public void addGrade(int grade) {
        grades.add(grade);
    }

    public String getName() {
        return name;
    }

    public ArrayList<Integer> getGrades() {
        return grades;
    }

    public double getAverage() {
        if (grades.isEmpty()) return 0.0;
        int sum = 0;
        for (int g : grades) sum += g;
        return (double) sum / grades.size();
    }

    public int getHighest() {
        int max = grades.get(0);
        for (int g : grades) if (g > max) max = g;
        return max;
    }

    public int getLowest() {
        int min = grades.get(0);
        for (int g : grades) if (g < min) min = g;
        return min;
    }
}