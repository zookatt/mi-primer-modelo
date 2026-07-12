package zotov;

public class Person {
    private String name;
    private String surname;
    private String id;
    private int year;
    private int age;

    public Person(String name, String surname, String id, int year) {
        this.name = name;
        this.surname = surname;
        this.id = id;
        this.year = year;

        this.age = calculateAge();
    }

    public int calculateAge() {
        return 2025 - year;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public String getId() {
        return id;
    }

    public int getYear() {
        return year;
    }

    public int getAge() {
        return age;
    }
}
