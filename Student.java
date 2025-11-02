public class Student {
    private String name;
    private String address;
    private double gpa;

    public Student(String name, String address, double gpa) {
        this.name = name;
        this.address = address;
        this.gpa = gpa;
    }

    public String getName() { return name; }
    public String getAddress() { return address; }
    public double getGpa() { return gpa; }

    @Override
    public String toString() {
        return name + ", " + address + ", GPA: " + String.format("%.2f", gpa);
    }
}
