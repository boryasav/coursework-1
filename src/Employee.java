public class Employee {

    private static int countID = 0;

    private String fio;
    private int department;
    private int salary;
    private int id;

    public Employee(String fio, int department, int salary) {
        this.fio = fio;
        this.department = department;
        this.salary = salary;
        this.id = countID++;
    }

    public String getFio() {
        return this.fio;
    }

    public int getDepartment() {
        return this.department;
    }

    public int getSalary() {
        return this.salary;
    }

    public int getId() {
        return id;
    }

    public void setDepartment(int newDepartment) {
        this.department = newDepartment;
    }

    public void setSalary(int newSalary) {
        this.salary = newSalary;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;

        if (object == null || getClass() != object.getClass())
            return false;

        Employee other = (Employee) object;

        return salary == other.salary;
    }

    @Override
    public String toString() {
        return "["+id+"]" + "\t" + fio + "; \t Отдел " + department + "; \t з/п: " + salary;
    }

    public  void printShortInfo() {
        System.out.print(fio + "; \t з/п: " + salary);
    }
}
