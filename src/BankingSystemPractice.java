import java.util.Scanner;

public class BankingSystemPractice {
    public static void Transactions(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your full name");
        String name = sc.nextLine();
        System.out.println("Enter your email");
        String email = sc.nextLine();
        System.out.println("Set your password");
        String password = sc.nextLine();
        System.out.println("Confirm password");
        String confirmPassword = sc.nextLine();

        System.out.println("Welcome " + name+ " " + "to our prestigous banking system");
        int deposit = 5000;
        System.out.println("You have an initial deposit of " + deposit + "$");

            boolean continueTransactions = true;
            while (continueTransactions) {

                System.out.println("What other thing would you like to do today "+ " "+ name);
                System.out.println("1.Withdrawal");
                System.out.println("2.Deposit");
                System.out.println("3.Transfer");
                System.out.println("4.Exit");


                switch(sc.nextLine()) {
                    case "1":
                        System.out.println("How much do you want to withdraw?");
                        Scanner sc1 = new Scanner(System.in);
                        int amount = sc1.nextInt();
                        if(amount <= deposit) {
                            deposit -= amount;
                            System.out.println("Enter your password");
                            Scanner pas  = new Scanner(System.in);
                            password = pas.nextLine();
                            if(password.equals(confirmPassword)) {
                                System.out.println("You have successfully withdrawn"+ " "+ amount+ "$"+ " "+ "and you have"+ " "+ deposit + "$"+ " "+"left");
                            } else if (!(password.equals(confirmPassword))) {
                                System.out.println("Incorrect password,you have 2 trials left");
                                password = pas.nextLine();
                                if(password.equals(confirmPassword)) {
                                    System.out.println("You have successfully withdrawn"+ " "+ amount+ "$"+ " "+ "and you have"+ " "+ deposit + "$"+ " "+"left");
                                }else if (!(password.equals(confirmPassword))) {
                                    System.out.println("Incorrect password,you have 1 trials left");
                                    password = pas.nextLine();
                                }if(password.equals(confirmPassword)) {
                                    System.out.println("You have successfully withdrawn"+ " "+ amount+ "$"+ " "+ "and you have"+ " "+ deposit + "$"+ " "+"left");
                                }else if (!(password.equals(confirmPassword))) {
                                    System.out.println("You can't withdraw, you are a fraudster");
                                }
                            }
                        }else{
                            System.out.println("Insufficient Funds");
                        }
                        break;

                    case "2":
                        System.out.println("How much do you want to deposit?");
                        Scanner sc2 = new Scanner(System.in);
                        int amount2= sc2.nextInt();
                        System.out.println("Enter your password");
                        Scanner sc3 = new Scanner(System.in);
                        password = sc3.nextLine();
                        if(password.equals(confirmPassword)) {
                            deposit += amount2;
                            System.out.println("Your new balance is "+ deposit);
                        } else {
                            System.out.println("Incorrect password");
                        }
                        break;

                    case "3":
                        System.out.println("How much do you want to transfer?");
                        Scanner sc5 = new Scanner(System.in);
                        int amount3= sc5.nextInt();
                        System.out.println("Enter your password");
                        Scanner sc6 = new Scanner(System.in);
                        password = sc6.nextLine();
                        if(password.equals(confirmPassword)) {
                            System.out.println("Enter Account number");
                            int accountnumber = sc6.nextInt();
                            if (amount3 <= deposit) {
                                deposit -= amount3;
                                System.out.println("You have sucessfully transferred"+" "+ amount3+" "+"to "+accountnumber );
                                System.out.println("Your new balance is"+ deposit);
                            }else{
                                System.out.println("Insufficient Funds");
                            }
                        }else {
                            System.out.println("Incorrect password");
                        }

                        break;

                    case "4":
                        System.out.println("Thank you for banking with us!");
                        continueTransactions = false;
                        break;

                    default:
                        System.out.println("Invalid option");
                        break;
                }

            }
        }

    public static void main(String[] args) {
        Transactions();
    }
    }
