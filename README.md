# Kata 2 · Reading Employees from a File and a URL

Software Engineering 2 · School of Computer Engineering (ULPGC)

Pablo Campos Rico

## Goal

A Java micro-project to practise **interface-based design**: the same `EmployeeReader` abstraction is implemented twice, once reading a local TSV file and once reading the same dataset from a URL. `Main` depends only on the interface, so the data source can be swapped without touching the rest of the code.

## Structure

```text
kata2/
├── pom.xml
├── .gitignore
├── employees.tsv                          # Local copy of the dataset
└── src/main/java/software/ulpgc/
    ├── Main.java                          # Entry point: only orchestrates the example
    ├── model/
    │   ├── Employee.java                  # Domain record
    │   └── Gender.java                    # Domain enum
    └── io/
        ├── EmployeeReader.java            # Reading abstraction (interface)
        ├── FileEmployeeReader.java        # Reads employees from a local file
        └── UrlEmployeeReader.java         # Reads employees from a URL
```

- **Base package:** `software.ulpgc`.
- **`Employee`** (`record`): immutable fields `name` and `gender`.
- **`Gender`** (`enum`): `Male`, `Female` (empty values are mapped to `null`).
- **`EmployeeReader`** (`interface`): `readAll()` returns a `List<Employee>`.
    - **`FileEmployeeReader`**: reads every line of a `File`, skips the header and parses each tab-separated row.
    - **`UrlEmployeeReader`**: opens the `URL` stream and applies the same parsing.
- **`Main`**: builds both readers, loads the employees from each source and checks that both results are equal.

Expected output:

```text
URL: 25 empleados
FILE: 25 empleados
¿Mismo resultado? true
```

Commits:

| Commit | Description |
|---|---|
| `project created and configurated` | Maven project setup |
| `model created, with Employee and Gender` | Domain model |
| `Interface EmployeeReader created and implemented with Urls and Files.` | `EmployeeReader` and its two implementations |
| `Main created` | `Main` orchestrating the example |
| `employees.tsv file added` | Local dataset |
| `Merge branch 'develop'` | `develop` → `master` |
| `docs: add README` | Documentation |

## Video

▶ [Watch the video](https://youtu.be/BgLDbHHqEPg)
