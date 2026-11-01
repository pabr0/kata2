package software.ulpgc.io;

import software.ulpgc.model.Employee;

import java.util.List;

public interface EmployeeReader {
    List<Employee> readAll();
}
