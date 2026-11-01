package software.ulpgc.io;

import software.ulpgc.model.Employee;
import software.ulpgc.model.Gender;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class UrlEmployeeReader implements EmployeeReader{
    private final URL url;

    public UrlEmployeeReader(URL url) {
        this.url = url;
    }

    @Override
    public List<Employee> readAll() {
        try {
            return loadFrom(url.openStream());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private List<Employee> loadFrom(InputStream inputStream) throws IOException {
        try (Reader reader = new InputStreamReader(inputStream)){
            return loadFrom(reader.readAllLines());
        }
    }

    private List<Employee> loadFrom(List<String> lines) {
        List<Employee> list = new ArrayList<>();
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
