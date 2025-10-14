package task3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Основной класс для работы со StreamAPI
 */
public class WorkWithStreamAPI {
    static ArrayList<Employee> employees = new ArrayList<>(Arrays.asList(
            (new Employee("IT", 75000.0, 28, "Иванов Иван Иванович")),
            (new Employee("HR", 55000.0, 32, "Петрова Мария Сергеевна")),
            (new Employee("Finance", 80000.0, 35, "Сидоров Алексей Петрович")),
            (new Employee("Marketing", 60000.0, 29, "Николаев Дмитрий Олегович"))
            ));

    /**
     * Главный метод для демонстрации работы StreamAPI
     * Преобразует список сотрудников {@link #employees} в список строк с полным именем и отделом каждого сотрудника
     * и выводит их на консоль.
     */
    public static void main(String[] args) {
        List<String> employeesString = new ArrayList<>(employees.stream()
                .map(employee -> employee.getFullName() + " - " + employee.getDepartment())
                .toList());
        employeesString.forEach(System.out::println);
    }
}
