package software.ulpgc;

import software.ulpgc.io.EmployeeReader;
import software.ulpgc.io.FileEmployeeReader;
import software.ulpgc.io.UrlEmployeeReader;
import software.ulpgc.model.Employee;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.List;

public class Main {
    static void main() throws IOException {
        EmployeeReader urlReader = new UrlEmployeeReader(
                new URL("https://raw.githubusercontent.com/sachin365123/CSV-files-for-Data-Science-and-Machine-Learning/refs/heads/main/Employee%20Dataset%20-%20TSV.txt"));
        EmployeeReader fileReader = new FileEmployeeReader(new File("employees.tsv"));

        List<Employee> fromUrl = urlReader.readAll();
        List<Employee> fromFile = fileReader.readAll();

        System.out.println("URL: " + fromUrl.size() + " empleados");
        System.out.println("FILE: " + fromFile.size() + " empleados");
        System.out.println("¿Mismo resultado? " + fromUrl.equals(fromFile));
    }
}