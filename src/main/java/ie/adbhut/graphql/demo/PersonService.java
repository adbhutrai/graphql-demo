package ie.adbhut.graphql.demo;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Component;

import ie.adbhut.graphql.demo.codegen.types.Person;

@Component
public class PersonService {
private static final List<Person> PERSONS = List.of(
    Person.newBuilder().id("1").firstName("John").lastName("Doe").build(),
    Person.newBuilder().id("2").firstName("Jane").lastName("Smith").build(),
    Person.newBuilder().id("3").firstName("Alice").lastName("Johnson").build(),
    Person.newBuilder().id("4").firstName("Bob").lastName("Brown").build(),
    Person.newBuilder().id("5").firstName("Charlie").lastName("Davis").build());

    public List<Person> getAllPersons() {
        return PERSONS;
    }

    
}
