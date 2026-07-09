public class Main {
    public static void main(String[] args) {
        EmployeeBook book = new EmployeeBook();

        System.out.println("Добавлен новый сотрудник в book: " +
                book.addEmployee(new Employee("Савченко Борис Сергеевич", 1, 200)));
        System.out.println("Добавлен новый сотрудник в book: " +
                book.addEmployee(new Employee("Жуков Матвей Иванович", 1, 250)));
        System.out.println("Добавлен новый сотрудник в book: " +
                book.addEmployee(new Employee("Альберт Денис Владимирович", 1, 100)));
        System.out.println("Добавлен новый сотрудник в book: " +
                book.addEmployee(new Employee("Шумилова Яна Игоревна", 2, 90)));
        System.out.println("Добавлен новый сотрудник в book: " +
                book.addEmployee(new Employee("Муканова Татьяна Юрьевна", 2, 100)));
        System.out.println("Добавлен новый сотрудник в book: " +
                book.addEmployee(new Employee("Чаплыгин Станислав Васильевич", 4, 160)));
        System.out.println("Добавлен новый сотрудник в book: " +
                book.addEmployee(new Employee("Панченко Анатолий Анатольевич", 4, 160)));
        System.out.println("Добавлен новый сотрудник в book: " +
                book.addEmployee(new Employee("Филякина Надежда Юрьевна", 4, 320)));
        System.out.println("Добавлен новый сотрудник в book: " +
                book.addEmployee(new Employee("Фомин Никита Никитович", 4, 200)));
        System.out.println("Добавлен новый сотрудник в book: " +
                book.addEmployee(new Employee("Пранкевич Жанна Викторовна", 5, 350)));
        System.out.println("Добавлен новый сотрудник в book: " +
                book.addEmployee(new Employee("Стороженко Денис Сергеевич", 5, 400)));

        EmployeeBook bookPartial = new EmployeeBook();
        System.out.println("Добавлен новый сотрудник в bookPartial: " +
                bookPartial.addEmployee(new Employee("Иванов Иван Иванович", 5, 350)));

        EmployeeBook bookEmpty = new EmployeeBook();

        book.printEmployeeBook();

        bookPartial.printEmployeeBook();

        bookEmpty.printEmployeeBook();

        System.out.println("Среднее значение зарплат");
        System.out.println("book = " + book.calculateAverageSalary());
        System.out.println("bookPartial = " + bookPartial.calculateAverageSalary());
        System.out.println("bookEmpty = " + bookEmpty.calculateAverageSalary());

        book.printTaxes("PROPORTIONAL");
        book.printTaxes("progressivE");
        bookPartial.printTaxes("gxhgfhffdx");

        int department = 1, indexingPercent = 10;
        System.out.println("Индексация зарплат всех сотрудников отдела " + department + " на " + indexingPercent + "%");
        System.out.print("До индексации");
        book.printEmployeeBook();
        book.indexationSalariesOfDepartment(1, 10);
        System.out.print("После индексации");
        book.printEmployeeBook();

        book.printFirstEmployeeWithGreaterSalaryOfDepartment(4, 160);
        book.printFirstEmployeeWithGreaterSalaryOfDepartment(3, 50);
        book.printFirstEmployeeWithGreaterSalaryOfDepartment(5, 350);

        bookPartial.printFirstEmployeeWithGreaterSalaryOfDepartment(5, 349);
        bookPartial.printFirstEmployeeWithGreaterSalaryOfDepartment(5, 350);
        bookPartial.printFirstEmployeeWithGreaterSalaryOfDepartment(1, 49);

        book.printEmployeesWithLowerSalary(200, 4);
        bookEmpty.printEmployeesWithLowerSalary(300, 2);
        bookPartial.printEmployeesWithLowerSalary(400, 5);


        Employee targetEmployee = book.getEmployeeByID(9);
        int targetSalary = targetEmployee.getSalary();
        System.out.print("Поиск сотрудника в книге с точки зрения бухгалтерского учёта (по зарплате " + targetSalary + ") в bookPartial: ");
        System.out.println(bookPartial.containsEmployeeBySalary(targetEmployee));

        targetEmployee = new Employee("Савченко Борис Сергеевич", 1, 55);
        targetSalary = targetEmployee.getSalary();
        System.out.print("Поиск сотрудника в книге с точки зрения бухгалтерского учёта (по зарплате " + targetSalary + ") в book: ");
        System.out.println(book.containsEmployeeBySalary(targetEmployee));

        int id = 3;
        System.out.println("\nПолучить сотрудника по id = " + id + " в book:\n" + book.getEmployeeByID(3));
        id = 5;
        System.out.println("\nПолучить сотрудника по id = " + id + " в bookPartial:\n" + bookPartial.getEmployeeByID(5));
        id = 11;
        System.out.println("\nПолучить сотрудника по id = " + id + " в bookPartial:\n" + bookPartial.getEmployeeByID(11));
        id = 2;
        System.out.println("\nПолучить сотрудника по id = " + id + " в bookEmpty:\n" + bookEmpty.getEmployeeByID(2));
    }
}