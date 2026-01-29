public class Main {
    public static void main(String[] args) {

        StudentManager manager = new StudentManager();

        manager.addStudent(new Student(101, "Arun", 85));
        manager.addStudent(new Student(102, "Divya", 92));
        manager.addStudent(new Student(103, "Kiran", 78));
        manager.addStudent(new Student(101, "Arun", 85)); // Duplicate

        manager.removeDuplicates();
        manager.sortStudents();

        manager.printReport();

        System.out.println("\nSearch Student ID 102:");
        System.out.println(manager.findStudentById(102));
    }
}
