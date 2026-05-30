import java.util.Objects;

public class Employee {
    private static int idCounter=1;
    private int id;
    private  String fullName;
    private  int departament;
    private int salary;

    public Employee(String fullName,int departament, int salary){
       this.id = idCounter++;
       this.fullName=fullName;
       this.departament=departament;
       this.salary=salary;
    }


    public int getId(){
      return id;
    }
    public String getFullName(){
        return fullName;
    }
    public int getDepartament(){
        return departament;
    }
    public int getSalary(){
        return salary;
    }

    public void setSalary(int salary){
        this.salary=salary;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) {
            return false;

        }
        Employee employee = (Employee) o;
        return  Objects.equals(salary, employee.salary);
    }
    @Override
    public String toString(){
        return "id "+id+" Отдел "+departament+" , Ф.И.О "+fullName+" , Зарплата "+ salary;
    }
    public void printShortInfo(){
        System.out.println(" Ф.И.О. "+fullName+ ", Зарплата "+ salary);
    }


}
