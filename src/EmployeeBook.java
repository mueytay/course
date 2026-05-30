import java.util.Arrays;
import java.util.Objects;

public class EmployeeBook {
    private Employee[] employees;

    public EmployeeBook() {
        this.employees = new Employee[10];
    }

    public void addEmployee(Employee employee) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = employee;
                break;

            }
        }
    }

    public void allEmployees() {
        System.out.println(" Все сотрудники ");
        for (Employee staff : employees) {
            if (staff != null) {
                System.out.println(staff.toString());
            }
        }
    }

    public double averageSalary() {
        double totalSalary = 0;
        int count = 0;
        for (Employee staff : employees) {
            if (staff == null) {
                break;
            }

            totalSalary += staff.getSalary();
            count++;
        }
        if (count == 0) return 0;
        return totalSalary / count;

    }

    public void taxCalculator(String taxType) {


        for (Employee staff : employees) {
            double tax = 0;
            if (staff == null) continue;
            switch (taxType.toUpperCase()) {

                case "PROPORTIONAL":
                    tax = staff.getSalary() * 0.13;
                    break;
                case "PROGRESSIVE":
                    double salary = staff.getSalary();
                    if (salary <= 150) {
                        tax = salary * 0.13;
                    } else if (salary <= 350) {
                        tax = salary * 0.17;
                    } else {
                        tax = salary * 0.21;
                    }
                    break;
            }
            System.out.println("ID " + staff.getId() + ", ФИО ," + staff.getFullName() + ", Зарплата ," + staff.getSalary() + ", Налог ," + tax);
        }
    }

    public void indexSalary(int departament, double percentage) {
        for (int i = 0; i < employees.length; i++) {
            Employee staff = employees[i];
            if (staff == null) continue;
            if (staff.getDepartament() != departament) continue;
            if (percentage == 0) continue;
            double indexSalary = staff.getSalary() * (1 + percentage / 100);
            int indexSalary1 = (int) indexSalary;
            staff.setSalary(indexSalary1);
            double prevSalary = staff.getSalary() / (1 + percentage / 100);
            int prevSalary1 = (int) Math.ceil(prevSalary);
            System.out.println(" ID ," + staff.getId() + ", ФИО ," + staff.getFullName() + ", Зарплата ," + prevSalary1 + ", Проиндексированная зарплата ," + indexSalary1);

        }
    }


    public void biggerSalary(int departament, int inputSalary) {
        for (Employee staff : employees) {

            if (departament != staff.getDepartament()) {
                System.out.println("Департамента не существует");
            } else if (staff.getSalary() > inputSalary) {
                System.out.print(" ID ," + staff.getId());
                staff.printShortInfo();
                break;
            }
        }
    }

    public void finfEmploeesalaryLesswage(int wage, int employeeNumber) {
        int count = 0;
        int index = 0;
        while (index < employees.length) {
            Employee staff = employees[index];
            if (staff != null && staff.getSalary() < wage) {
                System.out.println(" ID ," + staff.getId());
                count++;
            }
            index++;
            if (count >= employeeNumber) {
                break;
            }
        }
    }

    public boolean existEmployee(Employee targetEmployee) {
        if (targetEmployee == null) {
            return false;
        }
        int index = 0;
        while (index < employees.length) {
            Employee staff = employees[index];
            if (staff != null && staff.equals(targetEmployee) && staff.getSalary() != 0) {
                System.out.println(" Сотрудник найден");
                return true;
            }
            index++;
        }
        System.out.println("Сотрудник не найден");
        return false;
    }

    public boolean freeSpase(Employee newEmployee) {
        for (int i = 0; i < employees.length; i++) {
          if (employees[i]==null){
              System.out.println("true");
              return true;


            }
        }
        System.out.println("false");
        return false;
    }
    public void getEmployeeId(int id){
        for(Employee staff:employees){
            if (staff !=null && staff.getId()==id)
                System.out.println(employees[id]);
        }
    }
}