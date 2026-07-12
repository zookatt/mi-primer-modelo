package zotov;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PersonTest {
    @Test
    void shouldCreatePerson() {

        Person person = new Person(
                "Katia",
                "Zotova",
                "12345678A",
                1991);

        assertEquals("Katia", person.getName());
        assertEquals("Zotova", person.getSurname());
        assertEquals("12345678A", person.getId());
        assertEquals(1991, person.getYear());
    }

    @Test
    void shouldCalculateAge() {

        Person person = new Person(
                "Katia",
                "Zotova",
                "12345678A",
                1991);

        assertEquals(35, person.getAge());
    }
}
