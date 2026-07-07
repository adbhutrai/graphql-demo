package ie.adbhut.graphql.demo;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import ie.adbhut.graphql.demo.codegen.types.Account;

@Component
public class AccountService {
    private static final Logger log = LoggerFactory.getLogger(AccountService.class);
    private static final Map<String, List<Account>> ACCOUNTS_MAP = Map.of(
            "1", List.of(Account.newBuilder().id("1").name("John's Account").accountNumber("123456").build()),
            "2", List.of(Account.newBuilder().id("2").name("Jane's Account").accountNumber("654321").build()),
            "3", List.of(Account.newBuilder().id("3").name("Alice's Account").accountNumber("987654").build()));

    public List<Account> getPersonAccounts(String personId) {
        log.info("Fetching accounts for personId: {}", personId);
        try {
            Thread.sleep(1000); // Simulate a delay for demonstration purposes
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return ACCOUNTS_MAP.getOrDefault(personId, List.of());
    }

    public List<List<Account>> getPersonsAccounts(List<String> personIds) {
        log.info("Fetching accounts for personIds={}", personIds);
        try {
            Thread.sleep(1000); // Simulate a delay for demonstration purposes
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return personIds.stream()
                .map(ACCOUNTS_MAP::get)
                .toList();
    }
}