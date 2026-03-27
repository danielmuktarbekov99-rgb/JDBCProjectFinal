package service.serviceimpl;

import entity.Person;
import repository.PersonRepository;
import repository.repositoryimpl.PersonRepositoryImpl;
import service.PersonService;

import java.util.List;

public class PersonServiceImpl implements PersonService {

    private final PersonRepository personRepository = new PersonRepositoryImpl();
    @Override
    public void createTablePersons() {
        personRepository.createTablePersons();
    }

    @Override
    public void insertPerson(Person person) {
personRepository.insertPerson(person);
    }

    @Override
    public void updatePerson(Long id, Person person) {
personRepository.updatePerson(id,person);
    }

    @Override
    public Person findPersonById(Long id) {
        return personRepository.findPersonById(id);
    }

    @Override
    public void deletePersonById(Long id) {
personRepository.deletePersonById(id);
    }

    @Override
    public List<Person> findAllPersons() {
        return personRepository.findAllPersons();
    }
}
