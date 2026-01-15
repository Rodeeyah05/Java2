import java.util.Scanner;

public class BankingSystem {
    public static void BankSystem() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your FullName");
        String fullName = sc.nextLine();
        System.out.println("Enter your email");
        String email = sc.nextLine();
        System.out.println("Set your password");
        String password = sc.nextLine();
        System.out.println("Confirm your password");
        String confirmPassword = sc.nextLine();
        int deposit = 13000;
        System.out.println("Welcome to the Bank" + " "+ fullName +" "+ "your initial deposit is" +" "+ deposit);
        System.out.println("What would you like to do?");
        System.out.println("1. Withdrawal");
        System.out.println("2. Deposit");
        System.out.println("3. Transfer");
        System.out.println("4. Exit");
        String option = sc.nextLine();
            switch (option) {
                case "1":
                    System.out.println("How much do you want to withdraw?");
                    Scanner sc1 = new Scanner(System.in);
                    int amount = sc1.nextInt();
                    if (amount <= deposit) {
                        deposit -= amount;
                        System.out.println("Enter your password");
                        Scanner sc2 = new Scanner(System.in);
                        password = sc2.nextLine();
                        if (password.equals(confirmPassword)) {
                            System.out.println("You have successfully withdrawn, and your available balance is " + deposit);
                        } else {
                            System.out.println("Your password is incorrect, you are a fraudster");
                        }
                    } else {
                        System.out.println("Insufficient funds");
                    }
                    break;

                case "2":
                    System.out.println("How much do you want to deposit?");
                    Scanner sc2 = new Scanner(System.in);
                    int amount2 = sc2.nextInt();
                    System.out.println("Enter your password");
                    Scanner sc3 = new Scanner(System.in);
                    password = sc3.nextLine();
                    if (password.equals(confirmPassword)) {
                        amount2 += deposit;
                        System.out.println("you have successfully added " + amount2 + " " + fullName);
                    } else {
                        System.out.println("Your password is incorrect and you will not be able to deposit");
                    }
                    break;

                case "3":

                    System.out.println("How much do you want to transfer?");
                    Scanner sc4 = new Scanner(System.in);
                    int amount3 = sc4.nextInt();
                    System.out.println("Enter your password");
                    password = sc4.nextLine();
                    if (password.equals(confirmPassword)) {
                        System.out.println("Enter the account number of the person you want to transfer to");
                        Scanner sc5 = new Scanner(System.in);
                        String accountNumber = sc5.nextLine();
                        System.out.println("Enter amount to transfer");
                        Scanner sc6 = new Scanner(System.in);
                        amount3 = sc6.nextInt();
                        if (amount3 <= deposit) {
                            deposit -= amount3;
                            System.out.println("Transfer successful! New balance: " + deposit);
                        } else {
                            System.out.println("Insufficient funds");
                        }
                    } else {
                        System.out.println("Incorrect password,try again");
                        if(password.equals(confirmPassword)) {

                        }
                    }
                    break;

                case "4":
                    System.out.println("Thank you for your time"+ " "+ fullName);

                    break;

                default:
                    System.out.println("Invalid option");
                    break;
            }
        }
        public static void main(String[] args) {
        BankSystem();
        }
        }









//Create a simple banking system where the user is expected to enter their details
// e.g full name, email, setPin, then welcome the user with a deposit of 3000
// by displayong the user details with a menu that asks the user what they want to do
// or what transaction they want to makee.g Deposit withdrawal, Check balance, then exit
// any transaction should require a pin and must not be more than 3 trials else tell the
//user you are a fraudster
