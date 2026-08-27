package bank;

import java.util.Arrays;

public enum OperationResultStatus {
    SUCCESS(0), IOEXCEPTION(1), ILLEGAL_ARGUMENT(2), OVERDRAW(3), INACTIVE_ACCOUNT(4);

    final private int value;

    OperationResultStatus(int value) {
        this.value = value;
    }

    public static OperationResultStatus fromStatus(int status) {
        return Arrays.stream(OperationResultStatus.values()).filter(a -> a.getValue() == status).findFirst().orElse(IOEXCEPTION);
    }

    public int getValue() {
        return this.value;
    }
}
