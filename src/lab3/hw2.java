package lab3;

public class hw2 {

    static class Student {

        int id;
        String name;
        String surname;
        double gpa;

        public Student(int id, String name, String surname, double gpa) {
            this.id = id;
            this.name = name;
            this.surname = surname;
            this.gpa = gpa;
        }

        public String getData() {
            return "ID: " + id +
                    ", Student: " + name + " " + surname +
                    ", GPA: " + gpa;
        }
    }

    public static void main(String[] args) {

        Student[] students = {
                new Student(1, "Ilyas", "Zhuanyshev", 4.0),
                new Student(2, "Ainur", "Rafaelkyzy", 3.8),
                new Student(3, "Ali", "Kassymov", 3.5),
                new Student(4, "Dana", "Serikova", 3.9),
                new Student(5, "Arman", "Beketov", 3.2),
                new Student(6, "Alina", "Tulegen", 3.7),
                new Student(7, "Nursultan", "Abylov", 3.6),
                new Student(8, "Madina", "Iskakova", 3.95),
                new Student(9, "Dias", "Saparov", 2.9),
                new Student(10, "Zarina", "Omarova", 3.85)
        };

        // ===== Bubble Sort (Descending by GPA) =====
        for (int i = 0; i < students.length - 1; i++) {
            for (int j = 0; j < students.length - 1 - i; j++) {

                if (students[j].gpa < students[j + 1].gpa) {

                    Student temp = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = temp;
                }
            }
        }

        // ===== Print sorted array =====
        for (Student s : students) {
            System.out.println(s.getData());
        }
    }
}
