public class Employee extends Human {
    private String position;
    private float salary;

    public static int Count;

    public Employee(int age,String name,boolean work, String position, float salary) {
        super(age, name, work);
        this.position = position;
        this.salary = salary;
        Count++;
    }

    public String getPosition() {
        return position;
    }

    public void setJob(String position) {
        this.position = position;
    }

    public float getSalary() {
        return salary;
    }

    public void setSalary(float salary) {
        this.salary = salary;
    }
    @Override
    public String getStatus() {
        return "Employee working as " + position;
    }
}