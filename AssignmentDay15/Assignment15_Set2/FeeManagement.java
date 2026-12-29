
import java.util.*;
import java.util.function.*;

@FunctionalInterface
interface DiscountRule {

    double applyDiscount(double fee);

    default void displayRule(String name) {
        System.out.println(name + " discount applied");
    }
}

public class FeeManagement {

    static List<Student> students = new ArrayList<>();

    static DiscountRule earlyBird = fee -> fee * 0.90;

    static DiscountRule sibling = fee -> fee * 0.95;

    static DiscountRule scholarship = fee -> fee * 0.80;

    public static double calculateFee(Student student) {

        double fee = student.getFee();

        if (student.isEarlyBird()) {
            fee = earlyBird.applyDiscount(fee);
        }

        if (student.getSiblings() > 0) {
            fee = sibling.applyDiscount(fee);
        }

        if (student.getScholarshipPercentage() > 0) {
            fee = fee * (1 - student.getScholarshipPercentage() / 100);
        }

        return fee;
    }

    public static Optional<Student> findStudent(int id) {

        return students.stream()
                .filter(student -> student.getStudentId() == id)
                .findFirst();
    }

    public static void main(String[] args) {

        students.add(new Student(101, "Anita", 50000, 1, 10, true));
        students.add(new Student(102, "Bharath", 40000, 0, 20, false));
        students.add(new Student(103, "Charan", 60000, 2, 15, true));
        students.add(new Student(104, "Divya", 45000, 0, 0, true));
        students.add(new Student(105, "Ezhil", 55000, 1, 25, false));

        System.out.println("STUDENT FEE DETAILS");

        students.forEach(student -> {
            double finalFee = calculateFee(student);

            System.out.println("Student: " + student.getName());
            System.out.println("Original Fee: " + student.getFee());
            System.out.println("Final Fee: " + finalFee);
            System.out.println("--------------------");
        });

        Function<Double, Double> earlyBirdDiscount =
                fee -> fee * 0.90;

        Function<Double, Double> siblingDiscount =
                fee -> fee * 0.95;

        Function<Double, Double> scholarshipDiscount =
                fee -> fee * 0.80;

        Function<Double, Double> chainedDiscount =
                earlyBirdDiscount
                        .andThen(siblingDiscount)
                        .andThen(scholarshipDiscount);

        double result = chainedDiscount.apply(50000.0);

        System.out.println("Chained Discount Fee: " + result);

        Function<Double, Double> composedDiscount =
                scholarshipDiscount.compose(
                        siblingDiscount.compose(earlyBirdDiscount)
                );

        System.out.println("Composed Discount Fee: "
                + composedDiscount.apply(50000.0));

        Consumer<String> staticReference = System.out::println;

        staticReference.accept("Static method reference");

        FeeManagement manager = new FeeManagement();

        Supplier<List<Student>> boundReference = manager::getStudents;

        System.out.println("Total Students: "
                + boundReference.get().size());

        Function<String, Integer> unboundReference = String::length;

        System.out.println("Name Length: "
                + unboundReference.apply("Anita"));

        Supplier<Student> constructorReference =
                () -> new Student(106, "Farhan", 30000,
                        0, 10, false);

        Student newStudent = constructorReference.get();

        System.out.println("New Student: " + newStudent.getName());

        double fee = findStudent(101)
                .map(FeeManagement::calculateFee)
                .orElse(0.0);

        System.out.println("Optional Fee: " + fee);

        Student foundStudent = findStudent(103)
                .orElseThrow(() ->
                        new RuntimeException("Student not found"));

        System.out.println("Found Student: "
                + foundStudent.getName());

        findStudent(104).ifPresent(
                student -> System.out.println(
                        "Student Found: " + student.getName()
                )
        );
    }

    public List<Student> getStudents() {
        return students;
    }
}
