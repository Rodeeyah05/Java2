import java.util.Scanner;

public class Assignment {
    static int password = 1234;

    public static void AskPassword() {
        System.out.println("What is your role(Admin/User)?");
        Scanner sc = new Scanner(System.in);
        String role = sc.nextLine();
        System.out.println("What is your password");
        String password1 = sc.nextLine();

        if (password1.equals(String.valueOf(password))) {
            System.out.println("Password match");
        } else if (!password1.equals(String.valueOf(password))) {
            System.out.println("Password did not match, you have 2 trials left");
            password1 = sc.nextLine();

            if (password1.equals(String.valueOf(password))) {
                System.out.println("Password match");
            } else if (!password1.equals(String.valueOf(password))) {
                System.out.println("Password did not match, you have 1 trial left");
                password1 = sc.nextLine();

                if (password1.equals(String.valueOf(password))) {
                    System.out.println("Password match");
                } else {
                    System.out.println("No more access. Account locked.");
                }
            }
        }
    }

    public static void main(String[] args) {
        AskPassword();
    }
}