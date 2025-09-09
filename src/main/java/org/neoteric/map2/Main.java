package org.neoteric.map2;

public class Main {
    public static void main(String[] args) {
        EmployeeService service = new EmployeeService();

        System.out.println("Program started...");

        Employee emp = new Employee("1", "John Doe");


        for (int i = 0; i < 100000; i++) {
            Employee e = new Employee(String.valueOf(i), "Employee " + i);
            service.addEmployee(e, "Data " + i);


            if (i % 10000 == 0) {
                System.out.println("Added " + i + " employees");
            }
        }

        service.addEmployee(emp, "Target Employee");

        System.out.println("Finished adding employees");


        long startTime = System.nanoTime();
        String result = service.getEmployee(emp);
        long endTime = System.nanoTime();

        System.out.println("Employee data found: " + result);
        System.out.println("Time taken in nanoseconds: " + (endTime - startTime));
    }
}
