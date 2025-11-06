
import java.util.Scanner;

interface Login {
    boolean authenticate(String username, String password);
}

class ScannerLogin implements Login {
    private final String validUser = "user";
    private final String validPass = "pass123";
    
    public boolean authenticate(String username, String password) {
        return username.equals(validUser) && password.equals(validPass);
    }
    
    public static void main(String[] args) {
        ScannerLogin login = new ScannerLogin();
        Scanner sc = new Scanner(System.in);
        int attempts = 3;
        
        while (attempts > 0) {
            System.out.print("Enter username: ");
            String user = sc.nextLine();
            System.out.print("Enter password: ");
            String pass = sc.nextLine();
            
            if (login.authenticate(user, pass)) {
                System.out.println("Login successful!");
                break;
            } else {
                attempts--;
                System.out.println("Login failed, try again. Attempts left: " + attempts);
            }
        }
        
        if (attempts == 0) {
            System.out.println("Maximum attempts reached. Access denied.");
        }
        
        sc.close();
    }
}


