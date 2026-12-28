import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {

        Employee employee1 = new Employee(
                "Alex", "Morgan", "Developer", 27045.78
        );

        Employee employee2 = new Employee(
                "Emily", "Carter", "Manager", 50000.00
        );

        Employee employee3 = new Employee(
                "Daniel", "Brooks", "Designer", 40000.00
        );

        Student student1 = new Student(
                "Oliver", "Reed", 2.50
        );

        Student student2 = new Student(
                "Sophie", "Turner", 3.50
        );

        Student student3 = new Student(
                "Liam", "Parker", 2.20
        );

        ArrayList<Person> people = new ArrayList<Person>();

        people.add(employee1);
        people.add(employee2);
        people.add(employee3);

        people.add(student1);
        people.add(student2);
        people.add(student3);

        Collections.sort(people);

        printData(people);
    }

    public static void printData(Iterable<Person> people) {

        for (Person person : people) {
            System.out.printf(
                    Locale.US,
                    "%s earns %.2f tenge%n",
                    person.toString(),
                    person.getPaymentAmount()
            );
        }
    }
}
