package ie.adbhut.graphql.demo;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;

import ie.adbhut.graphql.demo.codegen.types.Account;
import org.dataloader.BatchLoader;

import com.netflix.graphql.dgs.DgsDataLoader;

@DgsDataLoader(name = "accountLoader")
public class AccountLoader implements BatchLoader<String, List<Account>> {

    private final AccountService accountService;

    public AccountLoader(AccountService accountService) {
        this.accountService = accountService;
    }

    @Override
    public CompletionStage<List<List<Account>>> load(List<String> personIds) {
        return CompletableFuture.supplyAsync(() -> accountService.getPersonsAccounts(personIds));
    }
}
