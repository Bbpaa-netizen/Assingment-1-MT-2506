import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter employee info:");

        System.out.print("Name: ");
        String employeeName = scanner.nextLine();

        System.out.print("Age: ");
        int employeeAge = scanner.nextInt();

        System.out.print("Is Employed? (true/false): ");
        boolean employeeIsEmployed = scanner.nextBoolean();

        scanner.nextLine();

        System.out.print("Position: ");
        String employeePosition = scanner.nextLine();

        System.out.print("Salary: ");
        float employeeSalary = scanner.nextFloat();

        Employee employee = new Employee(employeeAge, employeeName, employeeIsEmployed, employeePosition, employeeSalary);
        Student student = new Student(30, "John", true, "AITU", 3);
        Human human = new Human(40, "Aleksey", false);
        System.out.println("Total employees created: " + Employee.Count);
        System.out.println("Name: " + employee.getName());
        System.out.println("Age: " + employee.getAge());
        System.out.println("Position: " + employee.getPosition());
        System.out.println("Salary: " + employee.getSalary());
        human.introduce();
        student.introduce();
        employee.introduce();
        System.out.println(employee.getStatus());
        System.out.println(student.getStatus());
        System.out.println(human.getStatus());
    }
}

