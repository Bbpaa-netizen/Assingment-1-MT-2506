public class Human {
    private int age;
    private String name;
    private boolean work;

    public Human(int age, String name, boolean work) {
        this.age = age;
        this.name = name;
        this.work = work;
    }

    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public boolean isWork() {
        return work;
    }
    public void setWork(boolean work) {
        this.work = work;
    }

    public void introduce() {
        System.out.println("Hello, my name is " + name);
    }

    public String getStatus() {
        return "Human is " + age + " years old";
    }
}