public class Employee extends Person {

    private String position;
    private double salary;

    public Employee() {
        super();
        this.position = "";
        this.salary = 0;
    }

    public Employee(String name, String surname,
                    String position, double salary) {
        super(name, surname);
        this.position = position;
        this.salary = salary;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getPaymentAmount() {
        return salary;
    }

    public String toString() {
        return "Employee: " + super.toString();
    }

    public int compareTo(Person other) {
        if (this.getPaymentAmount() > other.getPaymentAmount()) {
            return 1;
        }

        if (this.getPaymentAmount() < other.getPaymentAmount()) {
            return -1;
        }

        return 0;
    }
}
