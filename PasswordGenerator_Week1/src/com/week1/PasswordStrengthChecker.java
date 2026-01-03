package src.com.week1;

public class PasswordStrengthChecker {
    public static String checkStrength(String password) {

        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSymbol = false;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                hasUpper = true;
            } else if (Character.isLowerCase(c)) {
                hasLower = true;
            } else if (Character.isDigit(c)) {
                hasDigit = true;
            } else {
                hasSymbol = true;
            }
        }

        int score = 0;
        if (hasUpper) score++;
        if (hasLower) score++;
        if (hasDigit) score++;
        if (hasSymbol) score++;
        if (password.length() >= 8) score++;
        if (password.length() >= 12) score++;

        if (score >= 6) {
            return "Very Strong Password";
        } else if (score >= 4) {
            return "Strong Password";
        } else if (score >= 3) {
            return "Medium Password";
        } else {
            return "Weak Password";
        }
    }

    
}
