import java.util.Scanner;
public class nestedbank {
public static void main(String[] args) {
double balance = 1000.00;
try {
Scanner scanner = new Scanner(System.in);
System.out.print("Enter withdrawal amount: $");
try {
double amount = scanner.nextDouble(); 
if (amount > balance) {
throw new ArithmeticException("Not enough money in your account!");
}
balance -= amount;
System.out.println("Withdrawal successful! New balance: $" + balance);
} 
catch (ArithmeticException e) {
System.out.println("Transaction Failed: " + e.getMessage());
} 
finally {
System.out.println("[Receipt: Transaction step completed]");
}
} 
catch (Exception e) {
System.out.println("System Error: Invalid input typed.");
} 
finally {
System.out.println("[System: Bank session closed safely]");
}
}
}
