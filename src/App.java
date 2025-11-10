import java.util.Scanner;



public class App { // Muss noch ab Nr. 2 weiter machen. Also ab Default Password!!!
    public static void main(String args[]) {
        menu();
    }

    private static void menu() {
        PasswordManager pm = new PasswordManager(); //Objekt Passwortmanager
        int userEgb = 0;
        try(Scanner egb = new Scanner(System.in)) {
            do {
                System.out.printf("PASSWORD MANAGER - please select:\n" + //
                            "0: end program\n" + //
                            "1: change password\n" + //
                            "2: check password\n");
                if (!egb.hasNextInt()) {
                    System.out.println("Error! No valid menu entry. Exiting...");
                    egb.nextLine();
                    userEgb = 0;
                    continue;
                } else {
                    userEgb = egb.nextInt();
                    egb.nextLine();
                    switch(userEgb) {
                        case 0:
                        System.out.println("Exiting...");
                        break;
                        case 1:
                        System.out.println("Enter current password:");
                        String oldPw = egb.nextLine();
                        if (pm.checkPass(oldPw)) {
                            System.out.printf("Requirements:\n" + //
                            "8 characters in total\n" + //
                            "One number\n" + //
                            "One special character (* , - , /, ...)\n" + //
                            "One uppercase character\n" + //
                            "and the new password must differ from the old one.\n" + //
                            "Enter new password:\n" + //
                            "8.char ↓\n");
                            String newPw = egb.nextLine();
                            System.out.printf("Confirm new password:\n" + //
                            "8.char ↓\n");
                            String confPw = egb.nextLine();

                            pm.setPass(newPw, confPw, oldPw);
                        } else {
                            System.out.println("Wrong password!");
                        }
                        break;
                        case 2:
                        System.out.println("Enter current password: ");
                        String pwToCheck = egb.nextLine();
                        if (pm.checkPass(pwToCheck)) {
                            System.out.println("Password is correct!");
                        } else {
                            System.out.println("Password is incorrect!");
                        }
                        break;
                        default:
                        System.out.println("Input error! Enter a number corresponding to a menu item!");
                    }
                }
            } while (userEgb != 0);
        }
    }
}
