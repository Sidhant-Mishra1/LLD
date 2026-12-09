package SOLID.LSP;
import java.util.ArrayList;
public class LspViolated{

    abstract class Account{

        public abstract void deposit();
        public abstract void withdraw();

    }

    public class Savings extends Account{

        @Override
        public void deposit(){

            System.out.println("Depositing money into the Savings account...");

        }
        
        public void withdraw(){

            System.out.println("Withdrawing money from the Savings account...");

        }

    }

    public class Current extends Account{

        @Override
        public void deposit(){

            System.out.println("Depositing money into the Current account...");
            
        }

        public void withdraw(){

            System.out.println("Withdrawing money from the Current account...");

        }

    }

    public class FixedDeposit extends Account{

        @Override
        public void deposit(){

            System.out.println("Depositing money into the Fixed deposit account...");

        }

        public void withdraw(){

            throw new UnsupportedOperationException("Withdrawal not allowed");

        }

    }

    public static void main(){

        LspViolated LspViolated = new LspViolated();
        LspViolated.Account savingsAccount = LspViolated.new Savings();
        LspViolated.Account currentAccount = LspViolated.new Current();
        LspViolated.Account fixedDepositAccount = LspViolated.new FixedDeposit();

        ArrayList<LspViolated.Account>Accounts = new ArrayList<>();
        Accounts.add(savingsAccount);
        Accounts.add(currentAccount);
        Accounts.add(fixedDepositAccount);

        for(int i=0;i<Accounts.size();i++){
            Accounts.get(i).deposit();
            Accounts.get(i).withdraw();
        }

    }

}