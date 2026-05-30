//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Employee staff1 = new Employee("Иван Иванович Иванов", 1, 50);
        Employee staff2 = new Employee("Олег Иванович Иванов", 1, 250);
        Employee staff3 = new Employee("Иван Олегович Иванов", 1, 0);
        Employee staff4 = new Employee("Иван Иванович Петров", 2, 100);
        Employee staff5 = new Employee("Петр Иванович Иванов", 3, 100);
        Employee staff6 = new Employee("Иван Петрович Сидоров", 4, 150);
        Employee staff7 = new Employee("Иван Львович Хазаров", 5, 450);

        System.out.println(staff1);
        System.out.println(staff2);
        System.out.println(staff3);
        System.out.println(staff4);
        System.out.println(staff5);
        System.out.println(staff6);
        System.out.println(staff7);

        staff1.printShortInfo();
        staff2.printShortInfo();
        staff3.printShortInfo();
        staff4.printShortInfo();
        staff5.printShortInfo();
        staff6.printShortInfo();
        staff7.printShortInfo();

        System.out.println(staff1.equals(staff2));
        System.out.println(staff2.equals(staff3));
        System.out.println(staff3.equals(staff4));
        System.out.println(staff4.equals(staff5));
        System.out.println(staff4.equals(staff6));
        System.out.println(staff4.equals(staff7));

        EmployeeBook employeeBook = new EmployeeBook();
        employeeBook.addEmployee(staff1);
        employeeBook.addEmployee(staff2);
        employeeBook.addEmployee(staff3);
        employeeBook.addEmployee(staff4);
        employeeBook.addEmployee(staff5);
        employeeBook.addEmployee(staff6);
        employeeBook.addEmployee(staff7);
        employeeBook.allEmployees();
        System.out.println(" средняя зарплата  " + employeeBook.averageSalary());
        System.out.println("Пропорциональный налог");
        employeeBook.taxCalculator("PROPORTIONAL");
        System.out.println("Прогрессивный  налог");
        employeeBook.taxCalculator("PROGRESSIVE");
        System.out.println("Индексация");
        employeeBook.indexSalary(1, 2.5);
        System.out.println("Зарплата болше чем заданная с учетом индексации");
        employeeBook.biggerSalary(1, 100);
        System.out.println("Номера сотрудников с зарплатой меньше wage");
        employeeBook.finfEmploeesalaryLesswage(450, 6);
        System.out.println("Есть ли сотрудник (по начислению зарплаты)");
        employeeBook.existEmployee(staff3);
        employeeBook.freeSpase(new Employee("Василий Иванович Чапаев", 1, 45));
        employeeBook.getEmployeeId(3);

    }
}