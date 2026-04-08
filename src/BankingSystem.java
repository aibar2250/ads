import java.util.*;

public class BankingSystem {

    static LinkedList<BankAccount> accounts = new LinkedList<>();
    static Stack<String> history = new Stack<>();
    static Queue<String> billQueue = new LinkedList<>();
    static Queue<String> accountRequests = new LinkedList<>();

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        accounts.add(new BankAccount(1,"Ali",150000));
        accounts.add(new BankAccount(2,"Sara",220000));

        while(true){

            System.out.println("\n1 Add Account");
            System.out.println("2 Show Accounts");
            System.out.println("3 Deposit");
            System.out.println("4 Withdraw");
            System.out.println("5 Transaction History");
            System.out.println("6 Bill Queue");
            System.out.println("7 Account Requests");
            System.out.println("8 Array Example");
            System.out.println("9 Exit");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch(choice){

                case 1:
                    addAccount();
                    break;

                case 2:
                    showAccounts();
                    break;

                case 3:
                    deposit();
                    break;

                case 4:
                    withdraw();
                    break;

                case 5:
                    transactionHistory();
                    break;

                case 6:
                    billQueue();
                    break;

                case 7:
                    accountRequests();
                    break;

                case 8:
                    arrayExample();
                    break;

                case 9:
                    System.exit(0);

            }
        }
    }

    static void addAccount(){

        System.out.println("Enter username:");
        String name=scanner.nextLine();

        accounts.add(new BankAccount(accounts.size()+1,name,0));

        System.out.println("Account added successfully");
    }

    static void showAccounts(){

        System.out.println("Accounts List:");

        for(BankAccount acc:accounts){
            acc.display();
        }
    }

    static void deposit(){

        System.out.println("Enter username:");
        String name=scanner.nextLine();

        System.out.println("Deposit amount:");
        double amount=scanner.nextDouble();

        for(BankAccount acc:accounts){

            if(acc.username.equals(name)){

                acc.balance+=amount;

                history.push("Deposit "+amount+" to "+name);

                System.out.println("New balance: "+acc.balance);
                return;
            }
        }

        System.out.println("Account not found");
    }

    static void withdraw(){

        System.out.println("Enter username:");
        String name=scanner.nextLine();

        System.out.println("Withdraw amount:");
        double amount=scanner.nextDouble();

        for(BankAccount acc:accounts){

            if(acc.username.equals(name)){

                acc.balance-=amount;

                history.push("Withdraw "+amount+" from "+name);

                System.out.println("New balance: "+acc.balance);
                return;
            }
        }

        System.out.println("Account not found");
    }

    static void transactionHistory(){

        System.out.println("Last transaction: "+history.peek());

        history.pop();

        System.out.println("Undo last transaction");
    }

    static void billQueue(){

        billQueue.add("Electricity Bill");
        billQueue.add("Internet Bill");

        System.out.println("Processing: "+billQueue.poll());

        System.out.println("Remaining: "+billQueue);
    }

    static void accountRequests(){

        accountRequests.add("John");
        accountRequests.add("Emma");

        System.out.println("Pending requests: "+accountRequests);

        String name=accountRequests.poll();

        accounts.add(new BankAccount(accounts.size()+1,name,0));

        System.out.println("Account created for "+name);
    }

    static void arrayExample(){

        BankAccount[] arr=new BankAccount[3];

        arr[0]=new BankAccount(1,"Ali",150000);
        arr[1]=new BankAccount(2,"Sara",220000);
        arr[2]=new BankAccount(3,"John",100000);

        for(BankAccount a:arr){
            a.display();
        }
    }

}