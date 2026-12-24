import java.util.ArrayList;

public class range_grades implements Comparable<range_grades> {
    private String name;
    private ArrayList<Integer> grades;

    public range_grades(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new RuntimeException("Имя не может быть пустым!");
        }
        this.name = name;
        this.grades = new ArrayList<>();
    }

    public String getName() { return name;}

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new RuntimeException("Имя не может быть пустым!");
        }
        this.name = name;
    }

    public ArrayList<Integer> getGrades() { return new ArrayList<>(grades);}

    // Добавление оценки с проверкой
    public void addGrade(int grade) {
        if (grade < 2 || grade > 5) {
            throw new RuntimeException("Некорректная оценка! Допустимый диапазон: от 2 до 5.");
        }
        grades.add(grade);
    }

    public void setGrades(ArrayList<Integer> grades) {
        if (grades == null) {
            throw new RuntimeException("Список оценок не может быть null!"); // выбрасывает исключение RuntimeException — тип исключения, которое сигнализирует о неправильных данных или ошибке во время выполнения программы.
        }
        ArrayList<Integer> newGrades = new ArrayList<>();
        for (int grade : grades) {
            if (grade < 2 || grade > 5) {
                throw new RuntimeException("Некорректная оценка: " + grade);
            }
            newGrades.add(grade);
        }
        this.grades = newGrades;
    }

    @Override
    public String toString() {return "Студент: " + name + "\nОценки: " + grades;}

    public double getAverageGrade() {
        if (grades.isEmpty()) {
            return 0;
        }
        int sum = 0;
        for (int grade : grades) {
            sum += grade;
        }
        return (double) sum / grades.size();
    }

    public boolean isExcellent() {
        if (grades.isEmpty()) {
            return false;
        }
        for (int grade : grades) {
            if (grade != 5) {
                return false;
            }
        }
        return true;
    }

    @Override
    public int compare(range_grades object) {
        double myAvg = this.getAverageGrade();
        double otherAvg = object.getAverageGrade();

        if (myAvg > otherAvg) return 1;
        if (myAvg < otherAvg) return -1;
        return 0;
    }
}
