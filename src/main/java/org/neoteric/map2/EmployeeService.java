package org.neoteric.map2;

import java.util.HashMap;
import java.util.Map;

public class EmployeeService {
    private Map<Employee, String> employeeMap = new HashMap<>();

    public void addEmployee(Employee emp, String value) {
        employeeMap.put(emp, value);
    }


    public String getEmployee(Employee emp) {
        return employeeMap.get(emp);
}
}
