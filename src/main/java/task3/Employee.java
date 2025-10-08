package task3;

/**
 * Класс, представляющий сотрудника с полями: полное имя, возраст, отдел и зарплата.
 * Используется для демонстрации работы с Stream API{@link workWithStreamAPI}.
 */
public class Employee {
    private  String fullName;
    private Integer age;
    private String department;
    private Double salary;

    public Employee(String department, Double salary, Integer age, String fullName) {
        this.department = department;
        this.salary = salary;
        this.age = age;
        this.fullName = fullName;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
