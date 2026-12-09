package SOLID.LSP;

public class LspFollowed {

    abstract class AccountWithDeposit{

        abstract void Deposit();

    }

    abstract class AccountWithWithdrawal extends AccountWithDeposit{

        abstract void Withdrawal();

        @Override

        abstract void Deposit();

    }

    public class SavingsAccount extends AccountWithWithdrawal{

        @Override

        public void Deposit(){

            System.out.println("Depositing money into the savings account...");

        }

        public void Withdrawal(){

            System.out.println("Withdrawing money from the savings account...");

        }

    }

    public class FixedDepositAccount extends AccountWithDeposit{

        @Override

        public void Deposit(){

            System.out.println("Depositing money into the savings account....");

        }

    }

    public static void main(){

        LspFollowed LspFollowed = new LspFollowed();

        LspFollowed.AccountWithWithdrawal savingsAccount = LspFollowed.new SavingsAccount();
        LspFollowed.AccountWithDeposit fixedDepositAccount = LspFollowed.new FixedDepositAccount();

        savingsAccount.Deposit();
        savingsAccount.Withdrawal();
        fixedDepositAccount.Deposit();
        
    }

}
