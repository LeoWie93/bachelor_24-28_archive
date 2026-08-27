package bank.actor.records;

import bank.Account;

public record GetAccountResponse(Account account, Exception error) {
   //we could implement non-canonical constructors and overload them
}
