public class GradeTracker {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Ali", "24P-0001", new int[] {85, 90, 95}),
            new Student("Sara", "24P-0002", new int[] {78, 82, 80}),
            new Student("Hamza", "24P-0003", new int[] {65, 70, 60})
        };

        for (Student s : students) {
            System.out.printf("%s: %.2f%n", s.name, s.average());
        }
    }
}
