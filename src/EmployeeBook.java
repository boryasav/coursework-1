public class EmployeeBook {

    private static final int BOOK_SIZE = 10;

    public Employee[] book = new Employee[BOOK_SIZE];

    public void printEmployeeBook() {
        System.out.println("\nСписок сотрудников:");

        for (Employee employee : book) {
            if (employee != null) {
                System.out.println(employee);
            }
        }
        System.out.println();
    }

    public double calculateAverageSalary() {
        double sum = 0;
        int count = 0;

        for (Employee employee : book) {
            if (employee == null) break;

            sum += employee.getSalary();
            count++;
        }

        return sum / count;
    }

    public void printTaxes(String typeTax) {
        System.out.println("\nРасчёт налогов по типу " + typeTax);

        double tax;
        for (Employee employee : book) {
            int salary = employee.getSalary();

            switch (typeTax.toUpperCase()) {
                case "PROPORTIONAL":
                    tax = salary * 0.13;
                    break;
                case "PROGRESSIVE":
                    if (salary < 150) {
                        tax = salary * 0.13;
                    } else if (salary < 350) {
                        tax = salary * 0.17;
                    } else
                        tax = salary * 0.21;
                    break;
                default:
                    System.out.println("Указан некорректный тип расчёта налогов\n");
                    return;
            }

            employee.printShortInfo();
            System.out.println("; \t налог = " + tax);
        }
        System.out.println();
    }

    public void indexationSalariesOfDepartment(int department, int indexingPercent) {
        for (Employee employee : book) {
            if (employee == null || employee.getDepartment() != department) continue;

            int salary = employee.getSalary();
            employee.setSalary((int) (salary * (1 + indexingPercent / 100f)));
        }
    }

    public void printFirstEmployeeWithGreaterSalaryOfDepartment(int department, int comparisonSalary) {
        System.out.println("Первый сотрудник отдела " + department + " с зарплатой больше " + comparisonSalary + ":");

        for (int i = 0; i < book.length; i++) {
            Employee employee = book[i];
            if (employee == null || employee.getDepartment() != department) continue;

            if (employee.getSalary() > comparisonSalary) {
                System.out.print("Найден сотрудник в книге на позиции " + i + ": ");
                employee.printShortInfo();
                System.out.println("\n");
                return;
            }
        }
        System.out.println("Сотрудник с указанными критериями не найден.\n");
    }

    public void printEmployeesWithLowerSalary(int wage, int employeeNumber) {
        System.out.println("Первые " + employeeNumber + " сотрудника(-ов) с зарплатой меньше " + wage + ":");

        int i = 0, count = 0;

        while (i < book.length && count < employeeNumber) {
            Employee employee = book[i];

            if (employee != null && employee.getSalary() < wage) {
                count++;
                System.out.print(count + ") ");
                employee.printShortInfo();
                System.out.println();
            }
            if (count == employeeNumber) {
                System.out.println("\n");
                break;
            }
            i++;
        }
        if (count == 0) System.out.println("Сотрудники с указанными критериями не найдены.\n");
        else if (count < employeeNumber) System.out.println("Сотрудников с указанными критериями больше не найдено.\n");
    }

    public boolean containsEmployeeBySalary(Employee otherEmployee) {
        for (Employee employee : book) {
            if (employee != null && employee.equals(otherEmployee))
                return true;
        }
        return false;
    }

    public boolean addEmployee(Employee newEmployee) {
        for (int i = 0; i < book.length; i++) {
            if (book[i] == null) {
                book[i] = newEmployee;
                return true;
            }
        }
        return false;
    }

    public Employee getEmployeeByID(int id) {
        for (Employee employee : book) {
            if (employee == null) continue;

            if (employee.getId() == id) {
                return employee;
            }
        }
        return null;
    }
}
