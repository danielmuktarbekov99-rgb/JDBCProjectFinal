package org.example;

import entity.Person;
import enums.Gender;
import service.PersonService;
import service.serviceimpl.PersonServiceImpl;

public class App {

    public static void main( String[] args ){
        PersonService personService = new PersonServiceImpl();

        personService.createTablePersons();

        personService.insertPerson(new Person("Daniel",18, "Male","daniel@gmail.com"));
        personService.insertPerson(new Person("Raatbek",19,"Male","raatbek@gmail.com"));

        System.out.println(personService.findPersonById(1L));

    }
}
