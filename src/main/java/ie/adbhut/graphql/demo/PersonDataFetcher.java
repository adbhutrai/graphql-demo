package ie.adbhut.graphql.demo;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import com.netflix.graphql.dgs.DgsComponent;
import com.netflix.graphql.dgs.DgsData;
import com.netflix.graphql.dgs.DgsDataLoader;
import com.netflix.graphql.dgs.DgsQuery;

import graphql.schema.DataFetchingEnvironment;
import ie.adbhut.graphql.demo.codegen.types.Account;
import ie.adbhut.graphql.demo.codegen.types.Person;
import org.dataloader.DataLoader;

@DgsComponent
public class PersonDataFetcher {

    private final PersonService personService;
    private final AccountService accountService;
    public PersonDataFetcher(PersonService personService, AccountService accountService) {
        this.personService = personService;
        this.accountService = accountService;
    }

    @DgsQuery
    public List<Person> persons() {
        return personService.getAllPersons();
    }

    @DgsData(parentType = "Person", field = "accounts")
    public CompletableFuture<List<Account>> accounts(DataFetchingEnvironment dfe) {
        Person person = dfe.getSource();
        DataLoader<String, List<Account>> dataLoader = dfe.getDataLoader("accountLoader");
        return dataLoader.load(person.getId());
    }
}
