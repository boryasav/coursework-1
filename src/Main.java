public class Main {
    public static void main(String[] args) {
        EmployeeBook book = new EmployeeBook();

        System.out.println(book.addToBook(new Employee("Савченко Борис Сергеевич", 1, 200)));
        System.out.println(book.addToBook(new Employee("Жуков Матвей Иванович", 1, 250)));
        System.out.println(book.addToBook(new Employee("Альберт Денис Владимирович", 1, 100)));
        System.out.println(book.addToBook(new Employee("Шумилова Яна Игоревна", 2, 90)));
        System.out.println(book.addToBook(new Employee("Муканова Татьяна Юрьевна", 2, 100)));
        System.out.println(book.addToBook(new Employee("Чаплыгин Станислав Васильевич", 4, 160)));
        System.out.println(book.addToBook(new Employee("Панченко Анатолий Анатольевич", 4, 160)));
        System.out.println(book.addToBook(new Employee("Филякина Надежда Юрьевна", 4, 320)));
        System.out.println(book.addToBook(new Employee("Фомин Никита Никитович", 4, 200)));
        System.out.println(book.addToBook(new Employee("Пранкевич Жанна Викторовна", 5, 350)));
        System.out.println(book.addToBook(new Employee("Стороженко Денис Сергеевич", 5, 400)));

        EmployeeBook book0 = new EmployeeBook();

        EmployeeBook bookPartial = new EmployeeBook();
        bookPartial.addToBook(new Employee("Иванов Иван Иванович", 5, 350));

        System.out.println("\nprintEmployeeBookInfo");
        book.printEmployeeBookInfo();
        System.out.println("-----");
        book0.printEmployeeBookInfo();
        System.out.println("-----");
        bookPartial.printEmployeeBookInfo();

        System.out.println("\naverageSalary");
        System.out.println(book.averageSalary());
        System.out.println("-----");
        System.out.println(book0.averageSalary());
        System.out.println("-----");
        System.out.println(bookPartial.averageSalary());

        System.out.println("\nprintTax: PROPORTIONAL");
        book.printTax("PROPORTIONAL");
        System.out.println("\nprintTax: PROGRESSIVE");
        book.printTax("PROGRESSIVE");
        System.out.println("\nprintTax: gxhgfhffdx");
        book.printTax("gxhgfhffdx");

        System.out.println("\nindexationSalariesOfDepartment");
        System.out.println("BEFORE");
        book.printEmployeeBookInfo();
        book.indexationSalariesOfDepartment(1, 10);
        System.out.println("AFTER");
        book.printEmployeeBookInfo();

        System.out.println("\nprintFirstEmployeeWithGreaterSalaryOfDepartment");
        book.printFirstEmployeeWithGreaterSalaryOfDepartment(4, 160);

        System.out.println("\nprintFirstEmployeeNumberWithSalaryLessWage");
        book.printFirstEmployeeNumberWithSalaryLessWage(200, 4);
        System.out.println("-----");
        book0.printFirstEmployeeNumberWithSalaryLessWage(300, 2);
        System.out.println("-----");
        bookPartial.printFirstEmployeeNumberWithSalaryLessWage(400, 5);


        System.out.println("\nfindEmployeeBySalary");
        System.out.println(bookPartial.findEmployeeBySalary(book.findEmployeeByID(9)));
        System.out.println(book.findEmployeeBySalary(new Employee("Савченко Борис Сергеевич", 1, 55)));

        System.out.println("\nfindEmployeeByID");
        System.out.println(book.findEmployeeByID(3));
        System.out.println(book0.findEmployeeByID(5));
    }
}