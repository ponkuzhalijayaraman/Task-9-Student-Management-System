import java.util.*;

public class StudentManager {

    private List<Student> studentList = new ArrayList<>();
    private Map<Integer, Student> studentMap = new HashMap<>();

    public void addStudent(Student student) {
        studentList.add(student);
        studentMap.put(student.getId(), student);
    }

    public void removeDuplicates() {
        Set<Student> set = new HashSet<>(studentList);
        studentList = new ArrayList<>(set);
    }

    public void sortStudents() {
        Collections.sort(studentList, new StudentComparator());
    }

    public Student findStudentById(int id) {
        return studentMap.get(id);
    }

    public void printReport() {
        System.out.println("\n--- Student Report ---");
        for (Student s : studentList) {
            System.out.println(s);
        }
    }
}
