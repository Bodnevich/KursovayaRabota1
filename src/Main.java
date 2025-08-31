//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static Employee[] employees = new Employee[10];

    public static void main(String[] args) {
        employees[0] = new Employee("Александр", "Жилкин", "Андреевич", 1, 100000);
        employees[1] = new Employee("Кристина", "Бодневич", "Сергеевна", 2, 80000);
        employees[2] = new Employee("Полина", "Секачева", "Андреевна", 3, 60000);
        employees[3] = new Employee("Ксения", "Тупикина", "Ярославовна", 4, 150000);
        employees[4] = new Employee("Евгений", "Мещеряков", "Викторович", 5, 100000);
        employees[5] = new Employee("Максим", "Сидоров", "Олегович", 3, 110000);
        employees[6] = new Employee("Евгений", "Лесников", "Александрович", 2, 70000);
        employees[7] = new Employee("Ольга", "Бобкина", "Денисовна", 5, 120000);
        employees[8] = new Employee("Виктор", "Иванов", "Геннадьевич", 4, 50000);
        employees[9] = new Employee("Марина", "Сапелкина", "Алексеевна", 2, 40000);

        System.out.println(employees[0].toString());
        System.out.println(employees[1].toString());
        System.out.println(employees[2].toString());
        System.out.println(employees[3].toString());
        System.out.println(employees[4].toString());
        System.out.println(employees[5].toString());
        System.out.println(employees[6].toString());
        System.out.println(employees[7].toString());
        System.out.println(employees[8].toString());
        System.out.println(employees[9].toString());
        System.out.println("Сумма ЗП всех сотрудников: " + calculateSumOfSalary());
        System.out.println("Сумма сотрудника с минимальной зарплатой: " + findSalaryMin());
        System.out.println("Сумма сотрудника с максимальной зарплатой: " + findSalaryMax());
        System.out.println("Средняя сумма зарплат: " + calculateAverageOfSalary());
        printFullName();
    }

    private static int calculateSumOfSalary() {
        int sum = 0;
        for (Employee employee : employees) {
            sum += employee.getSalary();
        }
        return sum;
    }

    private static int  findSalaryMin() {
        int employeesWithMinSalary = 0;
        for (int i = 0; i < employees.length; i++) {
            if (employeesWithMinSalary == 0 || employees[i].getSalary() < employeesWithMinSalary) {
                employeesWithMinSalary = employees[i].getSalary();
            }
        }
        return employeesWithMinSalary;
    }

    private static int  findSalaryMax() {
        int employeesWithMaxSalary = 0;
        for (int i = 0; i < employees.length; i++) {
            if (employeesWithMaxSalary == 0 || employees[i].getSalary() > employeesWithMaxSalary) {
                employeesWithMaxSalary = employees[i].getSalary();
            }
        }
        return employeesWithMaxSalary;
    }
    private static double calculateAverageOfSalary() {
        return (double) calculateSumOfSalary()/employees.length;
    }

    private static void printFullName() {
         for (Employee employee : employees) {
             System.out.println(employee.getLastName() + " " + employee.getFirstName() + " " + employee.getMiddleName());
         }
    }
}