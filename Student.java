import java.io.Serializable;

public class Student implements Serializable {

    private static final long serialVersionUID = 1L;

    private int studentId;
    private String name;
    private String department;
    private double gpa;

    public Student(int studentId, String name, String department, double gpa) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        setGpa(gpa);
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (gpa < 0.0 || gpa > 4.0) {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0");
        }
        this.gpa = gpa;
    }

    public String toCSV() {
        return studentId + "," + name + "," + department + "," + gpa;
    }

    @Override
    public String toString() {
        return String.format(
                "ID: %d | Name: %s | Department: %s | GPA: %.2f",
                studentId, name, department, gpa
        );
    }
}