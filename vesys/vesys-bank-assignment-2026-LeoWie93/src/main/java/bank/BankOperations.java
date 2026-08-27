package bank;

public enum BankOperations {
    CREATE_ACCOUNT(1),CLOSE_ACCOUNT(2), GET_ACCOUNT_NUMBERS(3), GET_ACCOUNT(4),GET_ALL_ACCOUNTS(5), TRANSFER(6), ACCOUNT_IS_ACTIVE(7), ACCOUNT_DEPOSIT(8), ACCOUNT_WITHDRAW(9);

    private final int value;

    BankOperations(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
