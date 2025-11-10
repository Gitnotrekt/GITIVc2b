class PasswordManager {
    private String password = "123456"; // Default password

    public boolean checkPass(String egb) {
        return password.equals(egb);
    }

    public void setPass(String newPassword, String confirmPassword, String oldPassword) {
        if (!password.equals(oldPassword)) {
            System.out.println("Erorr! Old Password doesn't match!");
            return;
        }

        if (newPassword.equals(oldPassword)) {
            System.out.println("Erorr! Old and new password mustn't match!");
            return;
        }

        if (!newPassword.equals(confirmPassword)) {
            System.out.println("Error! Passwords don't match!");
            return;
        }

        if (!isValidPass(newPassword)) {
            System.out.println("Error! New Password doesn't meet the requirements for a new password!");
            return;
        }

        password = newPassword;
    }

    private boolean isValidPass(String pw) {
        // Requirements: At least: 8 characters, 1 number, 1 special character and one upper case letter
        boolean hasNumber = pw.matches(".*[0-9].*"); //Beliebiges Zeichen, beliebig oft, Zeichenklasse, bel. Zeichen, bel. oft
        boolean hasSpecial = pw.matches(".*[\\*\\-\\/\\@\\#\\$\\%\\&\\!\\?].*");
        boolean hasUpper = pw.matches(".*[A-Z].*");
        boolean longEnough = pw.length() >= 8;

        return hasNumber && hasSpecial && hasUpper && longEnough;
    }

    public String getPass() {
        return password;
    }
}