public class EmployeeBook {

    public Employee[] book = new Employee[10];

    public void printEmployeeBookInfo() {

        for (Employee e : book) {
            if (e != null) {
                System.out.println(e.toString());
            }
        }
    }

    public double averageSalary() {
        int sumSalary = 0;
        int count = 0;

        for (Employee e : book) {
            if (e == null) break;

            sumSalary += e.getSalary();
            count++;
        }

        return (double) sumSalary / count;
    }

    public void printTax(String typeTax) {

        switch (typeTax) {
            case "PROPORTIONAL":
                for (Employee e : book) {
                    if (e == null) continue;

                    e.printShortInfo();
                    System.out.println("налог = " + (e.getSalary() * 0.13));
                }
                break;

            case "PROGRESSIVE":
                double tax;
                for (Employee e : book) {
                    if (e == null) continue;

                    int salary = e.getSalary();

                    if (salary < 150) {
                        tax = salary * 0.13;
                    } else if (salary < 350) {
                        tax = salary * 0.17;
                    } else tax = salary * 0.21;

                    e.printShortInfo();
                    System.out.println("налог = " + tax);
                }
                break;

            default:
                System.out.println("Указан некорректный тип расчёта налогов");
        }
    }

    public void indexationSalariesOfDepartment(int department, int indexingPercentage) {
        for (Employee employee : book) {
            if (employee == null || employee.getDepartment() != department) continue;

            double index = employee.getSalary() * (double) indexingPercentage / 100;
            int newSalary = employee.getSalary() + (int) index;
            employee.setSalary(newSalary);
        }
    }

    public void printFirstEmployeeWithGreaterSalaryOfDepartment(int department, int comparisonSalary) {
        for (int i = 0; i < 10; i++) {
            if (book[i] == null || book[i].getDepartment() != department) continue;

            if (book[i].getSalary() > comparisonSalary) {
                System.out.print("[" + i + "] ");
                book[i].printShortInfo();
                break;
            }
        }
    }

    public void printFirstEmployeeNumberWithSalaryLessWage(int wage, int employeeNumber) {
        int i = 0, count = 0;

        while (i < 10) {
            if (book[i] == null) {
                i++;
                continue;
            }

            if (book[i].getSalary() < wage) {
                book[i].printShortInfo();
                count++;
            }

            if (count == employeeNumber) break;

            i++;
        }
    }

    public boolean findEmployeeBySalary(Employee otherEmployee) {
        for (Employee employee : book) {
            if (employee.equals(otherEmployee)) return true;
        }
        return false;
    }

    public boolean addToBook(Employee newEmployee) {
        for (int i = 0; i < book.length; i++) {
            if (book[i] == null) {
                book[i] = newEmployee;
                return true;
            }
        }
        return false;
    }

    public Employee findEmployeeByID(int id) {
        for (Employee e : book) {
            if (e == null) continue;

            if (e.getId() == id) {
                return e;
            }
        }
        return null;
    }
}
