package software.ulpgc.io;

import software.ulpgc.model.Employee;
import software.ulpgc.model.Gender;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class FileEmployeeReader implements EmployeeReader{
    private final File file;

    public FileEmployeeReader(File file) {
        this.file = file;
    }

    @Override
    public List<Employee> readAll() {
        try{
            return loadFrom(Files.readAllLines(file.toPath()));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private List<Employee> loadFrom(List<String> lines) {
        List<Employee>list = new ArrayList<>();
        for (int i = 1; i < lines.size(); i++) {
            list.add(loadFrom(lines.get(i).split("\t")));
        }
        return list;
    }

    private Employee loadFrom(String[] fields) {
        return new Employee(fields[0], genderOf(fields[5]));
    }

    private Gender genderOf(String gender) {
        return gender.isEmpty() ? null : Gender.valueOf(gender);
    }
}
