package bank.actor.records;

public record GetAccountRequest(String accountNumber) {
    //we could validate the format of the accountNumber
}
