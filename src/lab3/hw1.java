package lab3;

public class hw1 {

    static class Student {

        int id;
        String name;
        String surname;
        double gpa;

        // Default constructor
        public Student() {
            this.id = 0;
            this.name = "Unknown";
            this.surname = "Unknown";
            this.gpa = 0.0;
        }

        // Parameterized constructor
        public Student(int id, String name, String surname, double gpa) {
            this.id = id;
            this.name = name;
            this.surname = surname;
            this.gpa = gpa;
        }

        public String getData() {
            return "ID: " + id + ", Student: "
                    + name + " " + surname
                    + ", GPA: " + gpa;
        }
    }

    public static void main(String[] args) {

        Student[] students = new Student[5];

        students[0] = new Student(1, "Ilyas", "Zhuanyshev", 4.0);
        students[1] = new Student(2, "Ainur", "Rafaelkyzy", 3.8);
        students[2] = new Student(3, "Ali", "Kassymov", 3.5);
        students[3] = new Student(4, "Dana", "Serikova", 3.9);
        students[4] = new Student(5, "Arman", "Beketov", 3.2);

        for (Student s : students) {
            System.out.println(s.getData());
        }
    }
}
