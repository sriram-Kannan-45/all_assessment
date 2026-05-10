package q3;

abstract class TransactionError extends Exception {
    int errorCode;

    public TransactionError(String msg, int errorCode) {
        super(msg);
        this.errorCode = errorCode;
    }

    public int getErrorCode() {
        return errorCode;
    }
}

class LowBalanceException extends TransactionError {
    double deficitAmount;

    public LowBalanceException(double deficitAmount) {
        super("Deficit Amount: " + deficitAmount, 2002);
        this.deficitAmount = deficitAmount;
    }
}

class AccountNotValidException extends TransactionError {
    String accNo;

    public AccountNotValidException(String accNo) {
        super("Invalid Account Number", 2001);
        this.accNo = accNo;
    }
}

class LimitExceededException extends TransactionError {
    double maxLimit;

    public LimitExceededException(double maxLimit) {
        super("Max Limit: " + maxLimit, 2003);
        this.maxLimit = maxLimit;
    }
}

class Validator {
    public static void checkTransaction(String accNo, double currentBalance,
                                        double transferAmount, double maxLimit)
            throws TransactionError {

        if (accNo == null || accNo.isEmpty()) {
            throw new AccountNotValidException(accNo);
        }

        if (transferAmount > maxLimit) {
            throw new LimitExceededException(maxLimit);
        }

        if (transferAmount > currentBalance) {
            double deficit = transferAmount - currentBalance;
            throw new LowBalanceException(deficit);
        }
    }
}

public class Banking {
    public static void main(String[] args) throws TransactionError {
        try {
            Validator.checkTransaction("", 1000, 5000, 2000);
        } catch (AccountNotValidException e) {
            System.out.println("Account Error: " + e.getMessage() +
                    " Code: " + e.getErrorCode());
        } catch (LowBalanceException e) {
            System.out.println("Balance Error: " + e.getMessage() +
                    " Code: " + e.getErrorCode());
        } catch (LimitExceededException e) {
            System.out.println("Limit Error: " + e.getMessage() +
                    " Code: " + e.getErrorCode());
        } finally {
            System.out.println("Done Checking");
        }
    }
}