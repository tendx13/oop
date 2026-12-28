public abstract class Person implements Payable, Comparable<Person> {

    private static int nextId = 1;

    private int id;
    private String name;
    private String surname;

    public Person() {
        this.id = nextId;
        nextId++;
        this.name = "";
        this.surname = "";
    }

    public Person(String name, String surname) {
        this.id = nextId;
        nextId++;
        this.name = name;
        this.surname = surname;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getPosition() {
        return "Student";
    }

    public abstract double getPaymentAmount();

    public String toString() {
        return id + ". " + name + " " + surname;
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
