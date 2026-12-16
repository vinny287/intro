public class Student {
    public String studentId;
    public String name;
    private double gpa;

    public Student(String studentId, String name, double gpa) {
        this.studentId = studentId;
        this.name = name;
        this.gpa = 0.0;
        setGpa(gpa);
    }

    public double getGpa() {          // геттер: только чтение
        return gpa;
    }

    public void setGpa(double newGpa) {   // сеттер: запись с проверкой
        if (newGpa >= 0.0 && newGpa <= 4.0) {
            this.gpa = newGpa;
            System.out.println("GPA updated to " + newGpa);
        } else {
            System.out.println("Error: GPA " + newGpa + " is invalid. Must be between 0.0 and 4.0.");
        }
    }

    public void displayStudentInfo() {
        System.out.println("ID: " + studentId + " | Name: " + name + " | GPA: " + gpa);
    }
}
