public class Student7 {
    String id;
    String name;
    double gpa;

    public Student7(String id, String name, double gpa) {
        this.id = id;
        this.name = name;
        this.gpa = gpa;
    }

    public void display() {
        System.out.println("รหัส: " + id +
                ", ชื่อ: " + name +
                ", GPA: " + gpa);
    }
}

